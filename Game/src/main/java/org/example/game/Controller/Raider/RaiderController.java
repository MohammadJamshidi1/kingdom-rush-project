package org.example.game.Controller.Raider;

import javafx.animation.KeyFrame;
import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Path;
import javafx.stage.Stage;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Controller.Spell.SpellController;
import org.example.game.Controller.Tower.TowerController;
import org.example.game.Database.Database;
import org.example.game.HelloApplication;
import org.example.game.Model.Player.Player;
import org.example.game.Model.Raider.*;
import org.example.game.View.Map1Controller;

import java.io.IOException;
import java.util.ArrayList;

@Setter
@Getter
public class RaiderController {

    public static Stage stage;

    public static PlayerController player;

    public static ArrayList<Timeline> towerAttack;

    public static Timeline check;

    private ArrayList<VBox> allRaiderVBoxes;

    private ArrayList<RaiderController> raiders;

    private ArrayList<VBox> vBoxes;

    private Raider raider;

    private int maxWave;

    private Button attack;

    private Timeline moveTimeline;

    private Timeline deathTimeline;

    public static Timeline towerTimeline;

    private PathTransition pathTransition;

    private Label heats;

    private Label coins;

    private int waveNumber;

    private int waveCount;

    private int healIndex = 0;

    private static int win = 0;
    public RaiderController(Raider raider){
        this.raider = raider;
    }

    public Raider createNewRaider(Raider raider){
        if (raider instanceof Bee){
            return new Bee(raider.getHealth() , raider.getSpeed() , raider.getLoot());

        }
        else if (raider instanceof Wulf){
            return new Wulf(raider.getHealth() , raider.getSpeed() , raider.getLoot());

        }
        else if (raider instanceof Knight){
            return new Knight(raider.getHealth() , raider.getSpeed() , raider.getLoot());

        }
        else if (raider instanceof Wizard){
            return new Wizard(raider.getHealth() , raider.getSpeed() , raider.getLoot());

        }

        return null;
    }
    public void moveAnimation(VBox vBox) {
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event -> {

            if (vBox.getChildren().isEmpty()){
                raiders.remove(this);
                vBoxes.remove(vBox);
                moveTimeline.stop();
                checkWin();
            }
            else {
                healIndex++;
                if (raider instanceof Wizard && healIndex == 10) {
                    raider.setHealth(4);
                    healIndex = 0;
                }

                ImageView image = (ImageView) vBox.getChildren().getFirst();

                int index = raider.getWalk().indexOf(image.getImage()) + 1;


                if (index >= raider.getWalk().size()) {
                    index = 0;
                }

                image.setImage(raider.getWalk().get(index));
                vBox.getChildren().setAll(image);
            }
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        moveTimeline = timeline;

        Map1Controller.timelines.add(timeline);
        SpellController.moveTimeLine.add(timeline);
    }

    public void move(Path path , VBox vBox) {

            PathTransition pt = new PathTransition();
            pt.setNode(vBox);
            pt.setPath(path);
            pt.setDuration(Duration.millis(raider.getSpeed() * 10000));
            pt.setCycleCount(1);
            pt.setAutoReverse(false);
            pt.play();

            pt.setOnFinished(event -> {
                moveTimeline.stop();

                if (Integer.parseInt(heats.getText()) > 0 && raider.isAlive()){
                    Platform.runLater(() -> {
                        heats.setText("" + (Integer.parseInt(heats.getText()) - 1));
                    });
                }

                vBoxes.remove(vBox);

                if (waveNumber < maxWave && vBoxes.isEmpty()) {
                    attack.setVisible(true);
                    attack.setDisable(false);
                }

                checkWin();
            });

            pathTransition = pt;

            SpellController.pathTransition.add(pt);
    }


    public void death(VBox vBox){
        Platform.runLater(() -> {
            coins.setText("" + (Integer.parseInt(coins.getText()) + raider.getLoot()));
        });

        pathTransition.stop();

        raider.setAlive(false);
        moveTimeline.stop();

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event -> {

            if (vBox.getChildren().isEmpty()){
                raiders.remove(this);
                vBoxes.remove(vBox);
                deathTimeline.stop();
                checkWin();
            }

            else {

                ImageView image = (ImageView) vBox.getChildren().getFirst();

                int index = raider.getDeath().indexOf(image.getImage()) + 1;

                if (index >= raider.getDeath().size()) {
                    index = 0;
                }

                image.setImage(raider.getDeath().get(index));
                vBox.getChildren().setAll(image);
            }
        }));

        if (!vBox.getChildren().isEmpty()) {
            timeline.setCycleCount(raider.getDeath().size());
            timeline.play();
        }

        timeline.setOnFinished(event -> {
            if (waveNumber < maxWave && vBoxes.isEmpty()) {
                System.out.println("in");
                attack.setVisible(true);
                attack.setDisable(false);
            }

            raiders.remove(this);
            vBoxes.remove(vBox);

            checkWin();

            vBox.getChildren().clear();
        });

        deathTimeline = timeline;
    }


    public void  checkWin(){
        if (vBoxes.isEmpty() && (waveNumber + 1) == waveCount && (Integer.parseInt(heats.getText()) > 0)) {
            if (towerAttack != null) {
                for (Timeline timeline : towerAttack) {
                    timeline.stop();
                }
            }
            if (check != null) {
                check.stop();
            }

            PauseTransition pauseTransition = new PauseTransition();
            pauseTransition.setDuration(Duration.millis(500));
            pauseTransition.play();

            pauseTransition.setOnFinished(event -> {

                    player.getPlayer().setGems(player.getPlayer().getGems() + 500);
                    player.getPlayer().setLevel(player.getPlayer().getLevel() + 1);
                    Database.getDatabase().win(player.getPlayer().getGems(), player.getPlayer().getLevel(), player.getPlayer().getID());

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
            });
        }
    }


}
