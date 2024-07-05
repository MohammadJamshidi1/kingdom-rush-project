package org.example.game.Model.Tower;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import org.example.game.Model.Raider.Raider;

import java.util.ArrayList;

public class ArcherTower extends Tower {

    private int targetIndex;

    private boolean isTargetSelected;

    private Raider selectedTarget;

    public ArcherTower(int destructionPower , int cost , int range){
        super(destructionPower, cost, range);
        this.targetIndex = 0;
        this.isTargetSelected = false;
    }

    public void defence(){

    }

    public void inRangeCheck(ArrayList<Raider> raiders , ArrayList<VBox> vBoxes , Circle range){
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(1000), event1 -> {


            boolean isInArea = isInRange(vBoxes.get(targetIndex), range);

            if (!isInArea) {
                isTargetSelected = false;
            }

            if (!isTargetSelected && isInArea) {
                selectedTarget = raiders.get(targetIndex);
                isTargetSelected = true;
            }

            if (isTargetSelected == true && isInArea == true) {
                System.out.println("inside if helth : " + selectedTarget.getHealth());
                selectedTarget.setHealth(selectedTarget.getHealth() - 1);
                System.out.println(selectedTarget.getHealth());

                if (selectedTarget.getHealth() <= 0) {
                    targetIndex++;
                    if (targetIndex >= raiders.size()){
                        targetIndex = 0;
                    }
//                    timelines.get(targetIndex).stop();
//                    death(raiders.get(targetIndex) , vBoxes.get(targetIndex));
//                    isTargetSelected = false;
                }
            }

        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

    }

    private boolean isInRange(VBox character, Circle area) {
        Bounds characterBound = character.getBoundsInParent();
        Bounds areaBounds = area.getBoundsInParent();

        return areaBounds.intersects(characterBound);
    }
}
