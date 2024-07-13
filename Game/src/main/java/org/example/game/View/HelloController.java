package org.example.game.View;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Controller.Spell.SpellController;
import org.example.game.Database.Database;
import org.example.game.HelloApplication;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import org.example.game.Model.Player.Player;
import org.example.game.Model.Spell.MagicSpell;


import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Map;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    public static Stage stage;

    public static MediaPlayer audio;

    public static PlayerController player;

    private String selectedSpellName;

    @FXML
    private Button back_btn;

    @FXML
    private ImageView background;

    @FXML
    private Button buy_btn;

    @FXML
    private Button done_btn;

    @FXML
    private ImageView flag2;

    @FXML
    private ImageView flag3;

    @FXML
    private ImageView flag4;

    @FXML
    private Button freeze_btn;

    @FXML
    private Label freeze_lbl;

    @FXML
    private ImageView gem;

    @FXML
    private HBox gemVbox;

    @FXML
    private Label gem_lbl;

    @FXML
    private Label goldBag_lbl;

    @FXML
    private Button goldBox_btn;

    @FXML
    private Button heartBox_btn;

    @FXML
    private Label heartBox_lbl;

    @FXML
    private Button littleBoy_btn;

    @FXML
    private Label littleBoy_lbl;

    @FXML
    private Button map1_btn;

    @FXML
    private ImageView mute;

    @FXML
    private Label password_lbl;

    @FXML
    private TextField password_txt;

    @FXML
    private AnchorPane root;

    @FXML
    private Label selectedSpell_lbl;

    @FXML
    private ImageView setting;

    @FXML
    private VBox settingVbox;

    @FXML
    private Label setting_lbl;

    @FXML
    private ImageView shop;

    @FXML
    private Label shopGem_lbl;

    @FXML
    private AnchorPane shopRoot;

    @FXML
    private ImageView store;

    @FXML
    private Button submit_btn;

    @FXML
    private Label username_lbl;

    @FXML
    private TextField username_txt;

    @FXML
    private ImageView volume;

    @FXML
    private HBox volumeHbox;

    @FXML
    void back(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/authentication/LoginSignupPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Start");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void openSetting(MouseEvent event) {
        if (settingVbox.isVisible()) {
            settingVbox.setVisible(false);
            settingVbox.setDisable(true);
        } else {
            username_txt.setText(player.getPlayer().getName());
            password_txt.setText(player.getPlayer().getPassword());

            settingVbox.setDisable(false);
            settingVbox.setVisible(true);
        }
    }


    @FXML
    void muteVolume(MouseEvent event) {
        if (volume.isVisible()) {
            audio.pause();
            volume.setVisible(false);
            volume.setDisable(true);

            mute.setVisible(true);
            mute.setDisable(false);
        } else {
            audio.play();
            volume.setVisible(true);
            volume.setDisable(false);

            mute.setVisible(false);
            mute.setDisable(true);
        }
    }

    @FXML
    void playMap1(ActionEvent event) throws IOException {
        Map1Controller.mapIndex = 0;
        play();
    }


    @FXML
    void playMap2(MouseEvent event) throws IOException {
        Map1Controller.mapIndex = 1;
        play();
    }

    @FXML
    void playMap3(MouseEvent event) throws IOException {
        Map1Controller.mapIndex = 2;
        play();
    }

    @FXML
    void playMap4(MouseEvent event) throws IOException {
        Map1Controller.mapIndex = 3;
        play();

    }


    private void play() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/Map1.fxml"));

        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void setChanges(ActionEvent event) {
        if (!player.getPlayer().getName().equals(username_txt.getText()) || !player.getPlayer().getPassword().equals(password_txt.getText())){

            Database.getDatabase().updateUserInfo(username_txt.getText() , password_txt.getText() , player.getPlayer().getName());

            player.getPlayer().setName(username_txt.getText());
            player.getPlayer().setPassword(password_txt.getText());


        }

        settingVbox.setDisable(true);
        settingVbox.setVisible(false);
    }


    @FXML
    void openStore(MouseEvent event) {
        shopRoot.setDisable(false);
        shopRoot.setVisible(true);

        shopGem_lbl.setText("" + player.getPlayer().getGems());

        for (Map.Entry<SpellController, Integer> spell : player.getPlayer().getBagPack().entrySet()){
            switch (spell.getKey().getSpell().getSpellName()){
                case "LittleBoy" -> {
                    littleBoy_lbl.setText(spell.getValue().toString());
                }

                case "Freeze" -> {
                    freeze_lbl.setText(spell.getValue().toString());
                }
                case "GoldBag" -> {
                    goldBag_lbl.setText(spell.getValue().toString());
                }
                case "HeartBox" -> {
                    heartBox_lbl.setText(spell.getValue().toString());
                }
            }
        }
    }


    @FXML
    void selectFreeze(ActionEvent event) {
        selectedSpellName = "Freeze";
        Platform.runLater(() -> {
            selectedSpell_lbl.setText("Freeze");
        });
        System.out.println("freeze select");
    }

    @FXML
    void selectGoldBox(ActionEvent event) {
        selectedSpellName = "GoldBag";
        Platform.runLater(() -> {
            selectedSpell_lbl.setText("GoldBag");
        });

        System.out.println("gold box select");

    }

    @FXML
    void selectHeartBox(ActionEvent event) {
        selectedSpellName = "HeartBox";
        Platform.runLater(() -> {
            selectedSpell_lbl.setText("HeartBox");
        });

        System.out.println("heart box select");
    }

    @FXML
    void selectLittleBoy(ActionEvent event) {
        selectedSpellName = "LittleBoy";
        Platform.runLater(() -> {
            selectedSpell_lbl.setText("LittleBoy");
        });

        System.out.println("little boy select");

    }

    @FXML
    void buySpell(ActionEvent event) {
        int cost = player.buySpell(selectedSpellName);

        if (cost > 0) {
            Platform.runLater(() -> {
                gem_lbl.setText("" + (Integer.parseInt(gem_lbl.getText()) - cost));
                shopGem_lbl.setText("" + (Integer.parseInt(shopGem_lbl.getText()) - cost));
                switch (selectedSpellName) {
                    case "LittleBoy" -> {
                        littleBoy_lbl.setText("" + (Integer.parseInt(littleBoy_lbl.getText()) + 1));
                    }

                    case "Freeze" -> {
                        freeze_lbl.setText("" + (Integer.parseInt(freeze_lbl.getText()) + 1));
                    }
                    case "GoldBag" -> {
                        goldBag_lbl.setText("" + (Integer.parseInt(goldBag_lbl.getText()) + 1));
                    }
                    case "HeartBox" -> {
                        heartBox_lbl.setText("" + (Integer.parseInt(heartBox_lbl.getText()) + 1));
                    }
                }
            });
        }
    }

    @FXML
    void exitShop(ActionEvent event) {
        shopRoot.setVisible(false);
        shopRoot.setDisable(true);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ArrayList<ImageView> maps = new ArrayList<>();

        maps.add(new ImageView());
        maps.add(flag2);
        maps.add(flag3);
        maps.add(flag4);


        for (int i = 0; i < Math.min(player.getPlayer().getLevel() , 4); i++) {
            maps.get(i).setVisible(true);
            maps.get(i).setDisable(false);
        }

        gem_lbl.setText("" + player.getPlayer().getGems());
        try {
            File file = new File(Paths.get("src/main/resources/org/example/game/audio/01. Main Theme.mp3").toAbsolutePath().toString());
            Media media = new Media(file.toURI().toURL().toExternalForm());
            audio = new MediaPlayer(media);
            audio.play();

            audio.setOnEndOfMedia(() -> {
                audio.play();
            });
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
