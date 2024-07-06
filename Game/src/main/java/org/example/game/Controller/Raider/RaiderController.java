package org.example.game.Controller.Raider;

import javafx.animation.KeyFrame;
import javafx.animation.PathTransition;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Path;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.example.game.Model.Raider.Raider;

@Setter
@Getter
public class RaiderController {

    private Raider raider;

    private Timeline moveTimeline;
    private Timeline deathTimeline;

    public static Timeline towerTimeline;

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

//        timelines.add(timeline);
//        vBoxes.add(vBox);


        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        moveTimeline = timeline;
    }

    public void move(Path path , VBox vBox) {
        PathTransition pt = new PathTransition();
        pt.setNode(vBox);
        pt.setPath(path);
        pt.setDuration(Duration.millis(raider.getSpeed() * 10000));
        pt.setCycleCount(1);
        pt.setAutoReverse(false);
        pt.play();
    }


    public void death(VBox vBox){
//        moveTimeline.stop();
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
        });

        deathTimeline = timeline;
    }


}
