package org.example.game.View;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.*;
import javafx.util.Duration;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Controller.Tower.TowerController;
import org.example.game.Model.Map.GameMap;
import org.example.game.Model.Tower.ArcherTower;
import org.example.game.Model.Tower.Tower;

import java.net.URL;
import java.util.*;

public class Map1Controller implements Initializable {

    private Map<Timeline, VBox> timelineVBoxMap = new HashMap<>();

    private ArrayList<VBox> allRaiderVBoxes = new ArrayList<>();
    private ArrayList<RaiderController> allRaiders = new ArrayList<>();
    private ArrayList<RaiderController> raiders = new ArrayList<>();
    private ArrayList<TowerController> towers = new ArrayList<>();
    private ArrayList<Timeline> timelines = new ArrayList<>();

    private ArrayList<VBox> vBoxes = new ArrayList<>();
    private VBox vBox;

    private Circle area;

    private boolean isTargetSelected = false;

    private RaiderController selectedTarget;

    private int targetIndex = 0;

    private int waveNumber = 0;

    private TowerController towerController;

    public static GameMap map1;

    @FXML
    private Button a;

    @FXML
    private Circle test;

    @FXML
    private ImageView mapImage;

    @FXML
    private Path path1;

    @FXML
    private Path path2;

    @FXML
    private Path path3;

    @FXML
    private AnchorPane root;

    @FXML
    void aaaaaa(ActionEvent event) {
//        timelineVBoxMap.put(t , vBox);
//        createTower();
    }

    @FXML
    void l(MouseEvent event) {
        System.out.println(event.getX());
        System.out.println(event.getY());
        addWaveRaiders();
        waveNumber++;
        vBox = vBoxes.getFirst();
        move();
        towerController.setRaiders(raiders);
        towerController.setVBoxes(vBoxes);
        towerController.setAllRaiderVBoxes(allRaiderVBoxes);
        towerController.setAllRaiders(allRaiders);
        towerController.inRangeCheck(area);
//        inAreaCheck();
    }

    private void createTower(){
        Tower tower = new ArcherTower(1 , 50 , 100);
        TowerController controller = new TowerController(tower);
        towerController = controller;
        Circle range = new Circle();
        range.setCenterX(map1.getTowersX().getFirst());
        range.setCenterY(map1.getTowersY().getFirst());
        range.setRadius(controller.getTower().getRange());
        range.setScaleX(1.2);
        area = range;
        root.getChildren().add(1 , range);
        towers.add(controller);
    }

    private void addWaveRaiders() {
        timelines.clear();
        raiders.clear();
        vBoxes.clear();
        System.out.println(waveNumber);
        ArrayList<RaiderController> wave = map1.getWaves().get(waveNumber);
        System.out.println(wave.size());
        for (RaiderController raider : wave) {
            raiders.add(raider);
            allRaiders.add(raider);
            VBox vBox = new VBox();
            ImageView imageView = new ImageView(raider.getRaider().getWalk().getFirst());

            vBox.setTranslateX(740);
            vBox.setTranslateY(-20);

            vBox.getChildren().add(imageView);
            root.getChildren().add(vBox);

            vBoxes.add(vBox);
            allRaiderVBoxes.add(vBox);


            raider.moveAnimation(vBox);
//            timeline(raider, vBox);

        }
    }

    private void move() {
//        Timeline check = inAreaCheck();

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(3000), event -> {

            int index = vBoxes.indexOf(vBox);

//            timelines.get(index).play();

            RaiderController raider = raiders.get(index);

            raider.move(path1 , vBox);

//            raider.move(path1 , vBox);
            index++;

            if (index >= vBoxes.size()) {
                index = 0;
            }

            vBox = vBoxes.get(index);

//            VBox raiderVbox = vBox;
//            PathTransition pt = new PathTransition();
//            pt.setNode(vBox);
//            pt.setPath(path1);
//            pt.setDuration(Duration.millis(raider.getSpeed() * 10000));
//            pt.setCycleCount(1);
//            pt.setAutoReverse(false);
//            pt.play();
//
//
//
//            pt.setOnFinished(e -> {
//                root.getChildren().remove(raiderVbox);
//                check.stop();
//            });

        }));
        timeline.setCycleCount(vBoxes.size());
        timeline.play();
    }

    private Timeline inAreaCheck() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(1000), event1 -> {
            boolean isInArea = isInArea(vBoxes.get(targetIndex), test);
            System.out.println("Area : " + isInArea);
            System.out.println("target : " + isTargetSelected);
            System.out.println("target index : " + targetIndex);
            if (!isInArea) {
                isTargetSelected = false;
            }

            if (!isTargetSelected && isInArea) {
                selectedTarget = raiders.get(targetIndex);
                isTargetSelected = true;
            }

            if (isTargetSelected == true && isInArea == true) {
                System.out.println("inside if helth : " + selectedTarget.getRaider().getHealth());
                selectedTarget.getRaider().setHealth(selectedTarget.getRaider().getHealth() - 1);
                System.out.println(selectedTarget.getRaider().getHealth());

                if (selectedTarget.getRaider().getHealth() <= 0) {
                    targetIndex++;
                    if (targetIndex >= raiders.size()){
                        targetIndex = 0;
                    }
                    timelines.get(targetIndex).stop();
//                    raiders.get(targetIndex).death(vBoxes.get(targetIndex));
                    isTargetSelected = false;
                }
            }

        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        return timeline;
    }

    private boolean isInArea(VBox character, Circle area) {
        Bounds characterBound = character.getBoundsInParent();
        Bounds areaBounds = area.getBoundsInParent();

        return areaBounds.intersects(characterBound);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        createTower();
//        addWaveRaiders();
    }
}

