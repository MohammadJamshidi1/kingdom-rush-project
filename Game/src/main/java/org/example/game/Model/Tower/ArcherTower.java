package org.example.game.Model.Tower;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import org.example.game.Model.Raider.Raider;

import java.nio.file.Paths;
import java.util.ArrayList;

public class ArcherTower extends Tower {


    public ArcherTower(int destructionPower , int cost , int range){
        super(destructionPower, cost, range);
        super.setTowerImages(addTowerImages());
    }

    @Override
    public ArrayList<Image> addTowerImages() {
        ArrayList<Image> tower = new ArrayList<>();

        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/archerTower2.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/archerTower3.png").toAbsolutePath());
        Image image3 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/archerTower4.png").toAbsolutePath());
        Image image4 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/archerTower/archerTower5.png").toAbsolutePath());

        tower.add(image1);
        tower.add(image2);
        tower.add(image3);
        tower.add(image4);

        return tower;
    }
}
