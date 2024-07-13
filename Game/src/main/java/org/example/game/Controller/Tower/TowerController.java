package org.example.game.Controller.Tower;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Raider.Bee;
import org.example.game.Model.Raider.Knight;
import org.example.game.Model.Raider.Raider;
import org.example.game.Model.Tower.ArcherTower;
import org.example.game.Model.Tower.Artillery;
import org.example.game.Model.Tower.Tower;
import org.example.game.Model.Tower.WizardTower;
import org.example.game.View.Map1Controller;

import java.sql.SQLOutput;
import java.util.ArrayList;


@Getter
@Setter
public class TowerController {

    public static AnchorPane root;

    private Tower tower;

    private ArrayList<RaiderController> raiders;

    private ArrayList<RaiderController> allRaiders;

    private ArrayList<VBox> allRaiderVBoxes;

    private ArrayList<VBox> vBoxes;

    private boolean isInArea;

    private int targetIndex = 0;

    private boolean isTargetSelected;

    private ArrayList<RaiderController> selectedTarget = new ArrayList<>();

    private Timeline inRangeCheck;

    private Timeline towerAttackTimeline;

    private Timeline artilleryAttackTimeLine;

    private ArrayList<Timeline> towerAttack = new ArrayList<>();

    public TowerController() {
        this.raiders = new ArrayList<>();
        this.vBoxes = new ArrayList<>();
        RaiderController.towerAttack = towerAttack;
    }

    public Image createTower(String towerType) {
        switch (towerType) {
            case "archer" -> {
                this.tower = new ArcherTower(1, 70, 100);
                return tower.getTowerImages().get(1);
            }
            case "wizard" -> {
                this.tower = new WizardTower(1, 100, 100);
                return tower.getTowerImages().getFirst();
            }
            case "artillery" -> {
                this.tower = new Artillery(1, 120, 125);
                return tower.getTowerImages().getFirst();
            }
        }
        return null;
    }

    public Image updateTower() {

        if (tower instanceof ArcherTower archerTower) {
            archerTower.setRange(archerTower.getRange() + 25);
            archerTower.setTowerLevel(archerTower.getTowerLevel() + 1);
            return archerTower.addTowerImages().get(2);

        } else if (tower instanceof WizardTower wizardTower) {
            wizardTower.setRange(wizardTower.getRange() + 25);
            wizardTower.setDestructionPower(wizardTower.getDestructionPower() + 1);
            wizardTower.setTowerLevel(wizardTower.getTowerLevel() + 1);
            return wizardTower.addTowerImages().get(1);

        } else if (tower instanceof Artillery artillery) {
            artillery.setBombRange(artillery.getBombRange() + 5);
            artillery.setRange(artillery.getRange() + 25);
            artillery.setDestructionPower(artillery.getDestructionPower() + 1);
            artillery.setTowerLevel(artillery.getTowerLevel() + 1);
            return artillery.getTowerImages().get(1);
        }

        return null;
    }


    public void inRangeCheck(Circle range) {
        if (inRangeCheck != null) {
            inRangeCheck.stop();
        }
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event1 -> {

            if (targetIndex >= vBoxes.size()) {
                targetIndex = 0;
            }

            if (targetIndex < vBoxes.size()) {
                isInArea = isInRange(vBoxes.get(targetIndex), range);

            } else {
                stopChecking();
            }

            if (isInArea) {

                isTargetSelected = true;

                if (tower instanceof Artillery) {
                    artilleryAttack(range, targetIndex);

                } else {
                    startAttack(range, targetIndex);

                }
            }

            targetIndex++;

        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        inRangeCheck = timeline;

        RaiderController.towerTimeline = timeline;

        RaiderController.check = inRangeCheck;

        Map1Controller.timelines.add(timeline);
    }

    public void stopChecking() {
        selectedTarget.clear();
        isInArea = false;
        inRangeCheck.stop();
    }


    private void artilleryAttack(Circle range, int index) {
        inRangeCheck.stop();

        Circle circle = new Circle();

        Artillery artillery = (Artillery) tower;

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(2000), event -> {

            if (index < raiders.size()) {
                if (raiders.get(index).getRaider() instanceof Bee) {
                    inRangeCheck.play();
                    stopArtillery();
                }
                else {

                    circle.setCenterX(vBoxes.get(index).getTranslateX());
                    circle.setCenterY(vBoxes.get(index).getTranslateY());
                    circle.setRadius(artillery.getBombRange());

                    for (int i = 0; i < vBoxes.size(); i++) {
                        if (isInRange(vBoxes.get(i), circle)) {
                            selectedTarget.add(raiders.get(i));
                        }
                    }
                    for (RaiderController raider : selectedTarget) {
                        raider.getRaider().setHealth(raider.getRaider().getHealth() - tower.getDestructionPower());
                    }

                    if (index < vBoxes.size()) {
                        boolean isInRange = isInRange(allRaiderVBoxes.get(index), range);
                        if (!isInRange) {
                            stopArtillery();
                            inRangeCheck.play();
                        }
                    }

                    for (RaiderController raider : selectedTarget) {
                        if (raider.getRaider().getHealth() <= 0) {

                            int raiderIndex = raiders.indexOf(raider);

                            if (raiderIndex >= 0) {
                                raiders.get(raiderIndex).death(vBoxes.get(raiderIndex));

                                isTargetSelected = false;

                                stopArtillery();

                                inRangeCheck.play();
                            }
                        }
                    }
                    selectedTarget.clear();
                }
            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        artilleryAttackTimeLine = timeline;

        towerAttack.add(timeline);

        Map1Controller.timelines.add(timeline);

    }

    private void stopArtillery() {
        artilleryAttackTimeLine.stop();
    }

    private void startAttack(Circle range, int index) {
        inRangeCheck.stop();

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(1000), event -> {
            if (index < raiders.size()) {


                Raider target = raiders.get(index).getRaider();

                if (tower instanceof ArcherTower && target instanceof Knight) {
                    target.setHealth(target.getHealth() - (tower.getDestructionPower() / 2));

                } else {
                    target.setHealth(target.getHealth() - tower.getDestructionPower());
                }

                if (index < vBoxes.size()) {
                    boolean isInRange = isInRange(vBoxes.get(index), range);

                    if (!isInRange) {
                        stopAttack();
                        inRangeCheck.play();
                    }
                }


                if (target.getHealth() <= 0) {
                    raiders.get(index).death(vBoxes.get(index));

                    isTargetSelected = false;

                    selectedTarget.clear();

                    inRangeCheck.play();
                    stopAttack();

                }
            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        towerAttackTimeline = timeline;

        towerAttack.add(timeline);

        Map1Controller.timelines.add(timeline);
    }

    private void stopAttack() {
        if (towerAttackTimeline != null) {

            towerAttackTimeline.stop();
            towerAttackTimeline = null;
            selectedTarget.clear();
        }
    }

    private boolean isInRange(VBox character, Circle area) {
        Bounds characterBound = character.getBoundsInParent();
        Bounds areaBounds = area.getBoundsInParent();

        return areaBounds.intersects(characterBound);
    }
}
