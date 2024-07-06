package org.example.game.Controller.Tower;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Raider.Raider;
import org.example.game.Model.Tower.ArcherTower;
import org.example.game.Model.Tower.Tower;

import java.util.ArrayList;


@Getter
@Setter
public class TowerController {

    private Tower tower;

    private ArrayList<RaiderController> raiders;
    private ArrayList<RaiderController> allRaiders;

    private ArrayList<VBox> allRaiderVBoxes;
    private ArrayList<VBox> vBoxes;

    private boolean isInArea;

    private int targetIndex = 0;

    private boolean isTargetSelected;

    private Raider selectedTarget;

    private Timeline inRangeCheck;

    private Timeline attackTimeline;

    public TowerController(){
        this.tower = new ArcherTower(1 , 50 , 100);;
        this.raiders = new ArrayList<>();
        this.vBoxes = new ArrayList<>();
    }


    public void createTower(double towerX , double towerY){
        Circle range = new Circle();
        range.setCenterX(towerX);
        range.setCenterY(towerY);
        range.setRadius(tower.getRange());
        range.setScaleX(1.2);
    }


    public void inRangeCheck(Circle range){
        if (inRangeCheck != null) {
            inRangeCheck.stop();
        }
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event1 -> {

            if (targetIndex >= allRaiderVBoxes.size()){
                targetIndex = 0;
            }

            if (allRaiders.isEmpty()){
                stopChecking();
            }

            isInArea = isInRange(allRaiderVBoxes.get(targetIndex), range);

            if (isInArea){
                selectedTarget = allRaiders.get(targetIndex).getRaider();
                isTargetSelected = true;
                stopChecking();
                System.out.println("index : " + targetIndex);
                System.out.println(vBoxes.size());
                startAttack(range , targetIndex);
            }

            targetIndex++;

        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        inRangeCheck = timeline;
        RaiderController.towerTimeline = timeline;

    }

    public void stopChecking(){
        inRangeCheck.stop();
    }

    private void startAttack(Circle range , int index){
        inRangeCheck.stop();
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(500) , event -> {

            selectedTarget.setHealth(selectedTarget.getHealth() - tower.getDestructionPower());
            System.out.println(selectedTarget.getHealth());

            if (allRaiderVBoxes.isEmpty()){
                stopAttack();
            }

            boolean isInRange = isInRange(allRaiderVBoxes.get(index) , range);
            System.out.println(index);
            System.out.println(isInRange);

            if (!isInRange){
                stopAttack();
                inRangeCheck.play();
            }


            if (selectedTarget.getHealth() <= 0) {

                if (allRaiderVBoxes.isEmpty()){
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
                selectedTarget = null;
                stopAttack();
                inRangeCheck.play();
                System.out.println(vBoxes.isEmpty());

            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        attackTimeline = timeline;

    }

    private void stopAttack(){
        System.out.println("stop");
        attackTimeline.stop();
    }

    private boolean isInRange(VBox character, Circle area) {
        Bounds characterBound = character.getBoundsInParent();
        Bounds areaBounds = area.getBoundsInParent();

        return areaBounds.intersects(characterBound);
    }
}
