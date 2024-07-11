package org.example.game.View;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Controller.Spell.SpellController;
import org.example.game.Controller.Tower.TowerController;
import org.example.game.HelloApplication;
import org.example.game.Model.Map.GameMap;
import org.example.game.Model.Spell.FreezeSpell;
import org.example.game.Model.Spell.GoldBagSpell;
import org.example.game.Model.Spell.HeartBoxSpell;
import org.example.game.Model.Spell.LittleBoySpell;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.*;

public class Map1Controller implements Initializable {

    public static Stage stage;

    public static PlayerController player;
    public static Map<SpellController , Integer> bagPackItems;
    private Map<Timeline, VBox> timelineVBoxMap = new HashMap<>();

    private ArrayList<VBox> allRaiderVBoxes = new ArrayList<>();
    private ArrayList<RaiderController> allRaiders = new ArrayList<>();
    private ArrayList<RaiderController> raiders = new ArrayList<>();
    private ArrayList<TowerController> towers = new ArrayList<>();
    public static ArrayList<Timeline> timelines = new ArrayList<>();

    private ArrayList<VBox> vBoxes = new ArrayList<>();

    private ArrayList<TowerController> towerControllers = new ArrayList<>();
    private VBox vBox;

    private ArrayList<Circle> areas = new ArrayList<>();

    private String selectedSpell;
    private ImageView selectedSpellImage;
    private int waveNumber = 0;
    private ImageView selectedTower;

    private Button tower_btn1;
    private Button tower_btn2;
    private Button tower_btn3;
    private Button tower_btn4;

    public static GameMap map;

    @FXML
    private Button attach;

    @FXML
    private ImageView bagPack;

    @FXML
    private Rectangle bagPackBackground;

    @FXML
    private HBox bagPackHbox;

    @FXML
    private ImageView bar;

    @FXML
    private ImageView coinBoxSpell;

    @FXML
    private Label coin_lbl;

    @FXML
    private Label freezeCount_lbl;

    @FXML
    private ImageView freezeSpell;

    @FXML
    private Label goldBagCount_lbl;

    @FXML
    private Label heartBoxCount_lbl;

    @FXML
    private ImageView heartBoxSpell;

    @FXML
    private Label heart_lbl;

    @FXML
    private ImageView littleBoxSpell;

    @FXML
    private Label littleBoyCount_lbl;

    @FXML
    private ImageView mapImage;

    @FXML
    private Path path1;

    @FXML
    private AnchorPane root;

    @FXML
    private ImageView tower1;

    @FXML
    private ImageView tower2;

    @FXML
    private ImageView tower3;

    @FXML
    private Label wave_lbl;

    @FXML
    void start(ActionEvent event) {

        addWaveRaiders();
        waveNumber++;
        vBox = vBoxes.getFirst();
        move();
        for (int i = 0; i < towerControllers.size(); i++) {
            towerControllers.get(i).setRaiders(raiders);
            towerControllers.get(i).setVBoxes(vBoxes);
            towerControllers.get(i).setAllRaiderVBoxes(allRaiderVBoxes);
            towerControllers.get(i).setAllRaiders(allRaiders);
            towerControllers.get(i).inRangeCheck(areas.get(i));
        }

        attach.setVisible(false);
        attach.setDisable(true);
        Platform.runLater(() -> {
            wave_lbl.setText(waveNumber + " / " + map.getWaves().size());
        });
    }

    @FXML
    void l(MouseEvent event) {
//        System.out.println(event.getX());
//        System.out.println(event.getY());
        if (selectedSpell != null) {
            SpellController spellController = bagPackItems.keySet().stream().filter(spell -> spell.getSpell().getSpellName().equals(selectedSpell)).toList().getFirst();
            spellController.setRaiderVBoxes(allRaiderVBoxes);
            spellController.setRaiders(allRaiders);
            spellController.drop();

            if (spellController.getSpell() instanceof LittleBoySpell) {
                littleBoyCount_lbl.setText("" + bagPackItems.get(spellController));
                selectLittleBoy(event);

            } else if (spellController.getSpell() instanceof FreezeSpell) {
                freezeCount_lbl.setText("" + bagPackItems.get(spellController));
                selectFreeze(event);
            } else if (spellController.getSpell() instanceof GoldBagSpell) {
                goldBagCount_lbl.setText("" + bagPackItems.get(spellController));
                selectGoldBag(event);

            } else if (spellController.getSpell() instanceof HeartBoxSpell) {
                heartBoxCount_lbl.setText("" + bagPackItems.get(spellController));
                selectHeartBox(event);
            }
        }
    }

    @FXML
    void selectTower(MouseEvent event) {
        ImageView choseTower = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/popUp.png").toAbsolutePath()));
        choseTower.setTranslateX(event.getSceneX());
        choseTower.setTranslateY(event.getSceneY());
        root.getChildren().add(choseTower);
    }


    private void addWaveRaiders() {
        timelines.clear();
        raiders.clear();
        vBoxes.clear();
        ArrayList<RaiderController> wave = map.getWaves().get(waveNumber);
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

            raider.setAllRaiderVBoxes(allRaiderVBoxes);

            raider.setWaveNumber(waveNumber);
            raider.setWaveCount(map.getWaves().size());

        }
    }

    private void move() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(2000), event -> {

            int index = vBoxes.indexOf(vBox);
            RaiderController raider = raiders.get(index);

            raider.setHeats(heart_lbl);
            raider.setCoins(coin_lbl);
            raider.move(path1, vBox);
            index++;

            if (index >= vBoxes.size()) {
                index = 0;
            }

            vBox = vBoxes.get(index);

        }));
        timeline.setCycleCount(vBoxes.size());
        timeline.play();

        timeline.setOnFinished(event -> {
            if (waveNumber < map.getWaves().size()) {
                attach.setVisible(true);
                attach.setDisable(false);
            }
        });
    }


    @FXML
    void selectGoldBag(MouseEvent event) {
        if (coinBoxSpell.getOpacity() == 1){
            coinBoxSpell.setOpacity(.5);
            selectedSpell = null;
            selectedSpellImage = null;
        }
        else {
            if (Integer.parseInt(goldBagCount_lbl.getText()) > 0) {
                selectedSpell = "GoldBag";
                if (selectedSpellImage != null) {
                    selectedSpellImage.setOpacity(0.5);
                }
                selectedSpellImage = coinBoxSpell;
                coinBoxSpell.setOpacity(1);

                SpellController.coins = coin_lbl;
            }
        }
    }

    @FXML
    void selectFreeze(MouseEvent event) {
        if (freezeSpell.getOpacity() == 1){
            freezeSpell.setOpacity(.5);
            selectedSpell = null;
            selectedSpellImage = null;
        }
        else {
            if (Integer.parseInt(freezeCount_lbl.getText()) > 0) {
                selectedSpell = "Freeze";
                if (selectedSpellImage != null) {
                    selectedSpellImage.setOpacity(0.5);
                }
                selectedSpellImage = freezeSpell;
                freezeSpell.setOpacity(1);
            }
        }
    }

    @FXML
    void selectHeartBox(MouseEvent event) {
        if (heartBoxSpell.getOpacity() == 1){
            heartBoxSpell.setOpacity(.5);
            selectedSpell = null;
            selectedSpellImage = null;
        }
        else {
            if (Integer.parseInt(heartBoxCount_lbl.getText()) > 0) {
                selectedSpell = "HeartBox";
                if (selectedSpellImage != null) {
                    selectedSpellImage.setOpacity(0.5);
                }
                selectedSpellImage = heartBoxSpell;
                heartBoxSpell.setOpacity(1);

                SpellController.hearts = heart_lbl;
            }
        }
    }

    @FXML
    void selectLittleBoy(MouseEvent event) {
        if (littleBoxSpell.getOpacity() == 1){
            littleBoxSpell.setOpacity(.5);
            selectedSpell = null;
            selectedSpellImage = null;
        }
        else {
            if (Integer.parseInt(littleBoyCount_lbl.getText()) > 0) {
                selectedSpell = "LittleBoy";
                if (selectedSpellImage != null) {
                    selectedSpellImage.setOpacity(0.5);
                }
                selectedSpellImage = littleBoxSpell;
                littleBoxSpell.setOpacity(1);
            }
        }
    }


    @FXML
    void bagPack(MouseEvent event) {
        if (bagPackHbox.isVisible()){
            bagPackHbox.setVisible(false);
            bagPackHbox.setDisable(true);
            bagPackBackground.setVisible(false);
            bagPackBackground.setDisable(true);

            selectedSpell = null;
            selectedSpellImage = null;
        }
        else {
            bagPackHbox.setVisible(true);
            bagPackHbox.setDisable(false);
            bagPackBackground.setVisible(true);
            bagPackBackground.setDisable(false);

        }
    }



        @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        TowerController.root = root;
        SpellController.root = root;

        heart_lbl.setText("20");
        coin_lbl.setText("" + map.getCoins());
        wave_lbl.setText(waveNumber + " / " + map.getWaves().size());

        heart_lbl.textProperty().addListener((p, o, n) -> {
            if (heart_lbl.getText().equals("0")) {
                System.out.println("Lose");

                backToHomePage();
            }
        });

        wave_lbl.textProperty().addListener((p , o , n) -> {
            if (waveNumber == map.getWaves().size() && allRaiderVBoxes.isEmpty() && Integer.parseInt(heart_lbl.getText()) > 0){
                System.out.println("win");
                backToHomePage();
            }
        });


        for (Map.Entry<SpellController , Integer> spell : bagPackItems.entrySet()){
            if (spell.getKey().getSpell() instanceof LittleBoySpell) {
                littleBoyCount_lbl.setText("" + spell.getValue());

            } else if (spell.getKey().getSpell() instanceof FreezeSpell) {
                freezeCount_lbl.setText("" + spell.getValue());

            } else if (spell.getKey().getSpell() instanceof GoldBagSpell) {
                goldBagCount_lbl.setText("" + spell.getValue());

            } else if (spell.getKey().getSpell() instanceof HeartBoxSpell) {
                heartBoxCount_lbl.setText("" + spell.getValue());
            }
        }



        for (int i = 0; i < map.getTowersX().size(); i++) {
            ImageView place = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/sp2.png").toAbsolutePath()));
            place.setLayoutX(map.getTowersX().get(i));
            place.setLayoutY(map.getTowersY().get(i));
            place.setFitWidth(70);
            place.setFitHeight(50);

            ImageView choseTower = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/popUp.png").toAbsolutePath()));
            choseTower.setLayoutX(place.getLayoutX() - 30);
            choseTower.setLayoutY(place.getLayoutY() - 35);
            choseTower.setVisible(false);
            choseTower.setDisable(true);

            ImageView updateBreakTower = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/upgrade.png").toAbsolutePath()));
            updateBreakTower.setLayoutX(place.getLayoutX() - 30);
            updateBreakTower.setLayoutY(place.getLayoutY() - 70);
            updateBreakTower.setVisible(false);
            updateBreakTower.setDisable(true);

            Button archerTower = new Button();
            archerTower.setPrefSize(30, 30);
            archerTower.setLayoutX(place.getLayoutX() - 24);
            archerTower.setLayoutY(place.getLayoutY() - 32);
            archerTower.setVisible(false);

            Button barracks = new Button();
            barracks.setPrefSize(30, 30);
            barracks.setLayoutX(place.getLayoutX() + 56);
            barracks.setLayoutY(place.getLayoutY() - 32);
            barracks.setVisible(false);
            barracks.setOnAction(event -> {
                System.out.println("clicked");
            });

            Button wizardTower = new Button();
            wizardTower.setPrefSize(30, 30);
            wizardTower.setLayoutX(place.getLayoutX() - 24);
            wizardTower.setLayoutY(place.getLayoutY() + 40);
            wizardTower.setVisible(false);


            Button artillery = new Button();
            artillery.setPrefSize(30, 30);
            artillery.setLayoutX(place.getLayoutX() + 56);
            artillery.setLayoutY(place.getLayoutY() + 40);
            artillery.setVisible(false);


            place.setOnMouseClicked(event -> {
                showHideChoseTower(choseTower, archerTower, barracks, wizardTower, artillery);
            });

            archerTower.setOnAction(event -> {
                TowerController controller = new TowerController();
                towerControllers.add(controller);
                Image towerImage = controller.createTower("archer");
                if (Integer.parseInt(coin_lbl.getText()) > controller.getTower().getCost()) {

                    ImageView tower = new ImageView(towerImage);
                    tower.setLayoutX(place.getLayoutX());
                    tower.setLayoutY(place.getLayoutY() - 50);

                    createRangeCircle(place.getLayoutX() + (place.getFitWidth() / 2), place.getLayoutY() + (place.getFitHeight() / 2), controller.getTower().getRange());

                    towers.add(controller);
                    root.getChildren().add(tower);
                    System.out.println("archer clicked");

                    showHideChoseTower(choseTower, archerTower, barracks, wizardTower, artillery);
                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - controller.getTower().getCost()));

                    Button upgrade = new Button();
                    upgrade.setPrefSize(35 , 30);
                    upgrade.setLayoutX(place.getLayoutX() + 15);
                    upgrade.setLayoutY(place.getLayoutY() - 65);
                    upgrade.setVisible(false);
                    upgrade.setDisable(true);

                    Button destroy = new Button();
                    destroy.setPrefSize(25 , 18);
                    destroy.setLayoutX(place.getLayoutX() + 20);
                    destroy.setLayoutY(place.getLayoutY() + 45);
                    destroy.setVisible(false);
                    destroy.setDisable(true);


                    root.getChildren().add(destroy);
                    root.getChildren().add(upgrade);
                    root.getChildren().add(updateBreakTower);

                    tower.setOnMouseClicked(event1 -> {
                        showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);
                        if (controller.getTower().getTowerLevel() > player.getPlayer().getLevel()) {
                            upgrade.setOnAction(event2 -> {
                                Image image = controller.updateTower("archer");
                                tower.setImage(image);
                                showHideUpdateBreakTower(updateBreakTower, upgrade, destroy);

                                if (Integer.parseInt(coin_lbl.getText()) >= 110) {
                                    controller.getTower().setCost(controller.getTower().getCost() + 110);
                                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - 110));
                                }
                            });
                        }
                        destroy.setOnAction(event2 -> {
                            controller.getInRangeCheck().stop();
                            controller.getTowerAttackTimeline().stop();
                            root.getChildren().remove(tower);
                            towerControllers.remove(controller);
                            towers.remove(controller);
                            showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);

                            coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) + (controller.getTower().getCost() / 2)));
                        });
                    });
                }
            });

            wizardTower.setOnAction(event -> {
                TowerController controller = new TowerController();
                towerControllers.add(controller);
                Image towerImage = controller.createTower("wizard");
                if (Integer.parseInt(coin_lbl.getText()) > controller.getTower().getCost()) {

                    ImageView tower = new ImageView(towerImage);
                    tower.setFitHeight(91);
                    tower.setFitWidth(65);
                    tower.setLayoutX(place.getLayoutX());
                    tower.setLayoutY(place.getLayoutY() - 30);

                    createRangeCircle(place.getLayoutX() + (place.getFitWidth() / 2), place.getLayoutY() + (place.getFitHeight() / 2), controller.getTower().getRange());

                    towers.add(controller);
                    root.getChildren().add(tower);

                    showHideChoseTower(choseTower, archerTower, barracks, wizardTower, artillery);
                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - controller.getTower().getCost()));

                    Button upgrade = new Button();
                    upgrade.setPrefSize(35 , 30);
                    upgrade.setLayoutX(place.getLayoutX() + 15);
                    upgrade.setLayoutY(place.getLayoutY() - 65);
                    upgrade.setVisible(false);
                    upgrade.setDisable(true);

                    Button destroy = new Button();
                    destroy.setPrefSize(25 , 20);
                    destroy.setLayoutX(place.getLayoutX() + 20);
                    destroy.setLayoutY(place.getLayoutY() + 45);
                    destroy.setVisible(false);
                    destroy.setDisable(true);

                    root.getChildren().add(destroy);
                    root.getChildren().add(upgrade);
                    root.getChildren().add(updateBreakTower);


                    tower.setOnMouseClicked(event1 -> {
                        showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);
                        if (controller.getTower().getTowerLevel() > player.getPlayer().getLevel()) {
                            upgrade.setOnAction(event2 -> {
                                Image image = controller.updateTower("archer");
                                tower.setImage(image);
                                showHideUpdateBreakTower(updateBreakTower, upgrade, destroy);

                                if (Integer.parseInt(coin_lbl.getText()) >= 110) {
                                    controller.getTower().setCost(controller.getTower().getCost() + 110);
                                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - 110));
                                }
                            });
                        }
                        destroy.setOnAction(event2 -> {
                            controller.getInRangeCheck().stop();
                            controller.getTowerAttackTimeline().stop();
                            root.getChildren().remove(tower);
                            towerControllers.remove(controller);
                            towers.remove(controller);
                            showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);

                            coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) + (controller.getTower().getCost() / 2)));
                        });
                    });
                }
            });


            artillery.setOnAction(event -> {

                TowerController controller = new TowerController();
                towerControllers.add(controller);
                Image towerImage = controller.createTower("artillery");
                if (Integer.parseInt(coin_lbl.getText()) > controller.getTower().getCost()) {

                    ImageView tower = new ImageView(towerImage);
                    tower.setFitHeight(91);
                    tower.setFitWidth(65);
                    tower.setLayoutX(place.getLayoutX());
                    tower.setLayoutY(place.getLayoutY() - 30);

                    createRangeCircle(place.getLayoutX() + (place.getFitWidth() / 2), place.getLayoutY() + (place.getFitHeight() / 2), controller.getTower().getRange());

                    towers.add(controller);
                    root.getChildren().add(tower);

                    showHideChoseTower(choseTower, archerTower, barracks, wizardTower, artillery);

                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - controller.getTower().getCost()));

                    Button upgrade = new Button();
                    upgrade.setPrefSize(35 , 30);
                    upgrade.setLayoutX(place.getLayoutX() + 15);
                    upgrade.setLayoutY(place.getLayoutY() - 65);
                    upgrade.setVisible(false);
                    upgrade.setDisable(true);


                    Button destroy = new Button();
                    destroy.setPrefSize(25 , 20);
                    destroy.setLayoutX(place.getLayoutX() + 20);
                    destroy.setLayoutY(place.getLayoutY() + 45);
                    destroy.setVisible(false);
                    destroy.setDisable(true);

                    root.getChildren().add(destroy);
                    root.getChildren().add(upgrade);
                    root.getChildren().add(updateBreakTower);


                    tower.setOnMouseClicked(event1 -> {
                        showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);
                        if (controller.getTower().getTowerLevel() > player.getPlayer().getLevel()) {
                            upgrade.setOnAction(event2 -> {
                                Image image = controller.updateTower("archer");
                                tower.setImage(image);
                                showHideUpdateBreakTower(updateBreakTower, upgrade, destroy);

                                if (Integer.parseInt(coin_lbl.getText()) >= 110) {
                                    controller.getTower().setCost(controller.getTower().getCost() + 110);
                                    coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) - 110));
                                }
                            });
                        }
                        destroy.setOnAction(event2 -> {
                            controller.getInRangeCheck().stop();
                            controller.getArtilleryAttackTimeLine().stop();
                            root.getChildren().remove(tower);
                            towerControllers.remove(controller);
                            towers.remove(controller);
                            showHideUpdateBreakTower(updateBreakTower , upgrade , destroy);

                            coin_lbl.setText("" + (Integer.parseInt(coin_lbl.getText()) + (controller.getTower().getCost() / 2)));
                        });
                    });
                }

            });

            root.getChildren().add(place);
            root.getChildren().add(archerTower);
            root.getChildren().add(barracks);
            root.getChildren().add(wizardTower);
            root.getChildren().add(artillery);
            root.getChildren().add(choseTower);

        }

    }

    private void  backToHomePage(){

        for (Timeline timeline : timelines) {
            timeline.stop();
        }

        FXMLLoader home = new FXMLLoader(HelloApplication.class.getResource("Pages/HomePage.fxml"));
        Scene scene = null;
        try {
            scene = new Scene(home.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.setTitle("Home");
        stage.setScene(scene);
        stage.show();
    }
    private void createRangeCircle(double centerX, double centerY, double towerRange) {
        Circle range = new Circle();
        range.setCenterX(centerX);
        range.setCenterY(centerY);
        range.setRadius(towerRange);
        range.setScaleX(1.2);
        range.setVisible(false);

        areas.add(range);
        root.getChildren().add(1, range);
    }


    private void showHideUpdateBreakTower(ImageView updateBreakTower , Button upgrade , Button destroy){
        if (updateBreakTower.isVisible()){
            updateBreakTower.setVisible(false);

            upgrade.setVisible(false);
            upgrade.setDisable(true);

            destroy.setVisible(false);
            destroy.setDisable(true);
        }
        else {
            updateBreakTower.setVisible(true);

            upgrade.setVisible(true);
            upgrade.setDisable(false);

            destroy.setVisible(true);
            destroy.setDisable(false);

        }
    }

    private void showHideChoseTower(ImageView choseTower, Button archerTower, Button barracks, Button wizardTower, Button artillery) {
        if (choseTower.isVisible()) {
            archerTower.setVisible(false);
            barracks.setVisible(false);
            wizardTower.setVisible(false);
            artillery.setVisible(false);
            choseTower.setVisible(false);
        } else {
            if (selectedTower != null) {
                selectedTower.setVisible(false);
                tower_btn1.setVisible(false);
                barracks.setVisible(false);
                tower_btn3.setVisible(false);
                tower_btn4.setVisible(false);
            }
            archerTower.setVisible(true);
            barracks.setVisible(false);
            wizardTower.setVisible(true);
            artillery.setVisible(true);
            choseTower.setVisible(true);

            selectedTower = choseTower;
            tower_btn1 = archerTower;
            tower_btn2 = barracks;
            tower_btn3 = wizardTower;
            tower_btn4 = artillery;
        }
    }
}

