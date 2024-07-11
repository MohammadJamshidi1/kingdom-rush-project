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
import org.example.game.Model.Raider.Raider;
import org.example.game.Model.Tower.ArcherTower;
import org.example.game.Model.Tower.Artillery;
import org.example.game.Model.Tower.Tower;
import org.example.game.Model.Tower.WizardTower;
import org.example.game.View.Map1Controller;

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

    public TowerController() {
        ;
        this.raiders = new ArrayList<>();
        this.vBoxes = new ArrayList<>();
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

    public Image updateTower(String towerType) {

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

            if (targetIndex >= allRaiderVBoxes.size()) {
                targetIndex = 0;
            }

            if (targetIndex >= allRaiderVBoxes.size()) {
                stopChecking();
            }

            isInArea = isInRange(allRaiderVBoxes.get(targetIndex), range);

            if (isInArea) {
                isTargetSelected = true;
                stopChecking();
                System.out.println("index : " + targetIndex);
                System.out.println(vBoxes.size());
                if (tower instanceof Artillery) {
                    artilleryAttack(range, targetIndex);
                } else {
                    selectedTarget.add(allRaiders.get(targetIndex));
                    startAttack(range, targetIndex);
                }
            }

            targetIndex++;

        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        inRangeCheck = timeline;
        RaiderController.towerTimeline = timeline;

        Map1Controller.timelines.add(timeline);
    }

    public void stopChecking() {
        inRangeCheck.stop();
    }


    private void artilleryAttack(Circle range, int index) {
        inRangeCheck.stop();
        Circle circle = new Circle();
        root.getChildren().add(1, circle);
        Artillery artillery = (Artillery) tower;
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(2000), event -> {

            circle.setCenterX(allRaiderVBoxes.get(index).getTranslateX());
            circle.setCenterY(allRaiderVBoxes.get(index).getTranslateY());
            circle.setRadius(artillery.getBombRange());

            for (int i = 0; i < allRaiderVBoxes.size(); i++) {
                if (isInRange(allRaiderVBoxes.get(i), circle)) {
                    selectedTarget.add(allRaiders.get(i));
                }
            }
            for (RaiderController raider : selectedTarget) {
                System.out.println(raider.hashCode());
                raider.getRaider().setHealth(raider.getRaider().getHealth() - tower.getDestructionPower());
                System.out.println(raider.getRaider().getHealth());
            }


            if (index >= allRaiderVBoxes.size()) {
                stopAttack();
            }

            boolean isInRange = isInRange(allRaiderVBoxes.get(index), range);
//            System.out.println(index);
//            System.out.println(isInRange);

            if (!isInRange) {
                stopArtillery();
                inRangeCheck.play();
                root.getChildren().remove(circle);
            }

            for (RaiderController raider : selectedTarget) {
                if (raider.getRaider().getHealth() <= 0) {

                    if (allRaiderVBoxes.isEmpty()) {
                        inRangeCheck.stop();
                    }
//                System.out.println("target index : " + index);
                    int raiderIndex = allRaiders.indexOf(raider);
                    if (raiderIndex >= 0) {
                        allRaiders.get(raiderIndex).getMoveTimeline().stop();
                        allRaiders.get(raiderIndex).death(allRaiderVBoxes.get(raiderIndex));
                        allRaiderVBoxes.remove(allRaiderVBoxes.get(raiderIndex));
//                    allRaiders.get(index).getMoveTimeline().stop();
//                    allRaiders.get(index).death(allRaiderVBoxes.get(index));
//                    allRaiderVBoxes.remove(allRaiderVBoxes.get(index));
//                if (vBoxes.contains(allRaiderVBoxes.get(index))) {
//                    vBoxes.remove(vBoxes.get(index));
//                }
                        allRaiders.remove(allRaiders.get(raiderIndex));
                        isTargetSelected = false;
//                    selectedTarget = null;
                        stopArtillery();
                        inRangeCheck.play();
//                System.out.println(vBoxes.isEmpty());
                    }
                }
            }
            selectedTarget.clear();
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        artilleryAttackTimeLine = timeline;

        Map1Controller.timelines.add(timeline);

    }

    private void stopArtillery() {
//        root.getChildren().remove(1);
        artilleryAttackTimeLine.stop();
    }

    private void startAttack(Circle range, int index) {
        inRangeCheck.stop();
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(1000), event -> {

            Raider target = selectedTarget.getFirst().getRaider();

            target.setHealth(target.getHealth() - tower.getDestructionPower());
            System.out.println(target.getHealth());

            if (index >= allRaiderVBoxes.size()) {
                stopAttack();
            }

            boolean isInRange = isInRange(allRaiderVBoxes.get(index), range);

            if (!isInRange) {
                stopAttack();
                inRangeCheck.play();
            }


            if (target.getHealth() <= 0) {

                if (allRaiderVBoxes.isEmpty()) {
                    inRangeCheck.stop();
                }
//                System.out.println("target index : " + index);
                allRaiders.get(index).getMoveTimeline().stop();
                allRaiders.get(index).death(allRaiderVBoxes.get(index));
                allRaiderVBoxes.remove(allRaiderVBoxes.get(index));
//                if (vBoxes.contains(allRaiderVBoxes.get(index))) {
//                    vBoxes.remove(vBoxes.get(index));
//                }
                allRaiders.remove(allRaiders.get(index));
                isTargetSelected = false;
//                selectedTarget = null;
                selectedTarget.clear();
                stopAttack();
                inRangeCheck.play();
//                System.out.println(vBoxes.isEmpty());

            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        towerAttackTimeline = timeline;

        Map1Controller.timelines.add(timeline);
    }

    private void stopAttack() {
        System.out.println("stop");
        towerAttackTimeline.stop();
    }

    private boolean isInRange(VBox character, Circle area) {
        Bounds characterBound = character.getBoundsInParent();
        Bounds areaBounds = area.getBoundsInParent();

        return areaBounds.intersects(characterBound);
    }
}
