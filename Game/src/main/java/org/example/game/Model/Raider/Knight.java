package org.example.game.Model.Raider;

import javafx.scene.image.Image;

import java.nio.file.Paths;
import java.util.ArrayList;

public class Knight extends Raider{

    public Knight(int health , int speed , int loot){
        super(health, speed, loot);
        super.setWalk(addWalkImages());
        super.setDeath(addDeathImages());
    }


    private ArrayList<Image> addWalkImages(){
        ArrayList<Image> walk = new ArrayList<>();

        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/1.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/2.png").toAbsolutePath());
        Image image3 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/3.png").toAbsolutePath());
        Image image4 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/4.png").toAbsolutePath());
        Image image5 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/5.png").toAbsolutePath());
        Image image6 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knight/6.png").toAbsolutePath());

        walk.add(image1);
        walk.add(image2);
        walk.add(image3);
        walk.add(image4);
        walk.add(image5);
        walk.add(image6);

        return walk;
    }

    private ArrayList<Image> addDeathImages(){
        ArrayList<Image> death = new ArrayList<>();

        Image image1  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/1.png").toAbsolutePath());
        Image image2  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/2.png").toAbsolutePath());
        Image image3  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/3.png").toAbsolutePath());
        Image image4  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/4.png").toAbsolutePath());
        Image image5  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/5.png").toAbsolutePath());
        Image image6  = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/knightDeath/6.png").toAbsolutePath());

        death.add(image1);
        death.add(image2);
        death.add(image3);
        death.add(image4);
        death.add(image5);
        death.add(image6);

        return death;
    }
}
