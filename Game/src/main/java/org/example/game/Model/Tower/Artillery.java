package org.example.game.Model.Tower;

import javafx.scene.image.Image;
import lombok.Getter;
import lombok.Setter;

import java.nio.file.Paths;
import java.util.ArrayList;

@Setter
@Getter

public class Artillery extends Tower {

    private int bombRange;
    public Artillery(int destructionPower , int cost , int range){
        super(destructionPower, cost, range);
        super.setTowerImages(addTowerImages());
        this.bombRange = 80;
    }

    @Override
    public ArrayList<Image> addTowerImages() {
        ArrayList<Image> tower = new ArrayList<>();

        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Artillery/artillery.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Artillery/BigBertha.png").toAbsolutePath());

        tower.add(image1);
        tower.add(image2);

        return tower;
    }
}
