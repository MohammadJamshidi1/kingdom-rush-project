package org.example.game.Controller.Raider;

import javafx.animation.KeyFrame;
import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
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
import org.example.game.HelloApplication;
import org.example.game.Model.Player.Player;
import org.example.game.Model.Raider.Raider;
import org.example.game.View.Map1Controller;

import java.io.IOException;
import java.util.ArrayList;

@Setter
@Getter
public class RaiderController {

    public static Stage stage;
    public static PlayerController player;

    private ArrayList<VBox> allRaiderVBoxes;
    private Raider raider;


    private Timeline moveTimeline;
    private Timeline deathTimeline;

    public static Timeline towerTimeline;

    private PathTransition pathTransition;

    private Label heats;

    private Label coins;

    private int waveNumber;

    private int waveCount;

    public RaiderController(Raider raider){
        this.raider = raider;
    }
    public void moveAnimation(VBox vBox) {
        if (deathTimeline != null) {
            deathTimeline.stop();
        }
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event -> {

            ImageView image = (ImageView) vBox.getChildren().getFirst();

            int index = raider.getWalk().indexOf(image.getImage()) + 1;



            if (index >= raider.getWalk().size()) {
                index = 0;
            }

            ImageView raiderPic = (ImageView) vBox.getChildren().getFirst();

            raiderPic.setImage(raider.getWalk().get(index));
            vBox.getChildren().setAll(raiderPic);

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
                if (Integer.parseInt(heats.getText()) > 0 && raider.isAlive()){
                    Platform.runLater(() -> {
                        heats.setText("" + (Integer.parseInt(heats.getText()) - 1));
                    });
                }
                allRaiderVBoxes.remove(vBox);
                checkWin();
            });

            pathTransition = pt;
        SpellController.pathTransition.add(pt);
    }


    public void death(VBox vBox){
        Platform.runLater(() -> {
            coins.setText("" + (Integer.parseInt(coins.getText()) + raider.getLoot()));
        });
        raider.setAlive(false);
        pathTransition.stop();

        moveTimeline.stop();
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), event -> {

            ImageView image = (ImageView) vBox.getChildren().getFirst();

            int index = raider.getDeath().indexOf(image.getImage()) + 1;

            if (index >= raider.getDeath().size()) {
                index = 0;
            }

            ImageView raiderPic = (ImageView) vBox.getChildren().getFirst();

            raiderPic.setImage(raider.getDeath().get(index));
            vBox.getChildren().setAll(raiderPic);

        }));

        timeline.setCycleCount(raider.getDeath().size());
        timeline.play();

        timeline.setOnFinished(event -> {
            vBox.getChildren().clear();
            allRaiderVBoxes.remove(vBox);
            checkWin();
        });

        deathTimeline = timeline;

        Map1Controller.timelines.add(timeline);


    }


    private void  checkWin(){
        if (allRaiderVBoxes.isEmpty() && (waveNumber + 1) == waveCount){
            PauseTransition pauseTransition = new PauseTransition();
            pauseTransition.setDuration(Duration.millis(500));
            pauseTransition.play();

            pauseTransition.setOnFinished(event -> {

                player.getPlayer().setGems(player.getPlayer().getGems() + 500);
                player.getPlayer().setLevel(player.getPlayer().getLevel() + 1);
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
