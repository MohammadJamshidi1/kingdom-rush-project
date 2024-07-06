package org.example.game.View;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Bounds;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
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
import java.nio.file.Paths;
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

    private ImageView selectedTower;

    private Button tower_btn1;
    private Button tower_btn2;
    private Button tower_btn3;
    private Button tower_btn4;

    public static GameMap map1;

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
    private ImageView tower1;

    @FXML
    private ImageView tower2;

    @FXML
    private ImageView tower3;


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

    @FXML
    void selectTower(MouseEvent event) {
        ImageView choseTower = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/popUp.png").toAbsolutePath()));
        choseTower.setTranslateX(event.getSceneX());
        choseTower.setTranslateY(event.getSceneY());
        root.getChildren().add(choseTower);
    }

    private void createTower(){
        TowerController controller = new TowerController();
        towerController = controller;
        Circle range = new Circle();
        range.setCenterX(map1.getTowersX().getFirst());
        range.setCenterY(map1.getTowersY().getFirst());
        range.setRadius(controller.getTower().getRange());
        range.setVisible(false);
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

        }
    }

    private void move() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(3000), event -> {

            int index = vBoxes.indexOf(vBox);
            RaiderController raider = raiders.get(index);

            raider.move(path1 , vBox);
            index++;

            if (index >= vBoxes.size()) {
                index = 0;
            }

            vBox = vBoxes.get(index);

        }));
        timeline.setCycleCount(vBoxes.size());
        timeline.play();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        createTower();

        for (int i = 0; i < map1.getTowersX().size(); i++) {
            ImageView place = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/sp2.png").toAbsolutePath()));
            place.setLayoutX(map1.getTowersX().get(i));
            place.setLayoutY(map1.getTowersY().get(i));
            place.setFitWidth(70);
            place.setFitHeight(50);

            ImageView choseTower = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/popUp.png").toAbsolutePath()));
            choseTower.setLayoutX(place.getLayoutX() - 30);
            choseTower.setLayoutY(place.getLayoutY() - 35);
            choseTower.setVisible(false);

            choseTower.setDisable(true);

            Button archerTower = new Button();
            archerTower.setPrefSize(30 , 30);
            archerTower.setLayoutX(place.getLayoutX() - 24);
            archerTower.setLayoutY(place.getLayoutY() - 32);
            archerTower.setVisible(false);
            archerTower.setOnAction(event -> {
                System.out.println("archer clicked");
            });

//            Button barracks = new Button();
//            barracks.setPrefSize(30 , 30);
//            barracks.setLayoutX(place.getLayoutX() + 56);
//            barracks.setLayoutY(place.getLayoutY() - 32);
//            barracks.setVisible(false);
//            barracks.setOnAction(event -> {
//                System.out.println("clicked");
//            });

            Button wizardTower = new Button();
            wizardTower.setPrefSize(30 , 30);
            wizardTower.setLayoutX(place.getLayoutX() - 24);
            wizardTower.setLayoutY(place.getLayoutY() + 40);
            wizardTower.setVisible(false);
            wizardTower.setOnAction(event -> {
                System.out.println("wizard clicked");
            });

            Button artillery = new Button();
            artillery.setPrefSize(30 , 30);
            artillery.setLayoutX(place.getLayoutX() + 56);
            artillery.setLayoutY(place.getLayoutY() + 40);
            artillery.setVisible(false);
            artillery.setOnAction(event -> {
                System.out.println("artillery clicked");
            });

            place.setOnMouseClicked(event -> {
                if (choseTower.isVisible()) {
                    archerTower.setVisible(false);
                    //                        barracks.setVisible(false);
                    wizardTower.setVisible(false);
                    artillery.setVisible(false);
                    choseTower.setVisible(false);
                }
                else {
                    if (selectedTower != null){
                        selectedTower.setVisible(false);
                        tower_btn1.setVisible(false);
//                        barracks.setVisible(false);
                        tower_btn3.setVisible(false);
                        tower_btn4.setVisible(false);
                    }
                    archerTower.setVisible(true);
                    // barracks.setVisible(false);
                    wizardTower.setVisible(true);
                    artillery.setVisible(true);
                    choseTower.setVisible(true);

                    selectedTower = choseTower;
                    tower_btn1 = archerTower;
                    // tower2 = barracks;
                    tower_btn3 = wizardTower;
                    tower_btn4 = artillery;
                }
            });

            root.getChildren().add(place);
            root.getChildren().add(archerTower);
//            root.getChildren().add(barracks);
            root.getChildren().add(wizardTower);
            root.getChildren().add(artillery);
            root.getChildren().add(choseTower);

        }
    }
}

