package org.example.game.Model.Raider;

import javafx.scene.image.Image;

import java.nio.file.Paths;
import java.util.ArrayList;

public class Wizard extends Raider{

    public Wizard(int health , int speed , int loot){
        super(health, speed, loot);
        super.setWalk(addFlyImages());
        super.setDeath(addDeathImages());
    }


    private ArrayList<Image> addFlyImages(){
        ArrayList<Image> fly = new ArrayList<>();

        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/1.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/2.png").toAbsolutePath());
        Image image3 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/3.png").toAbsolutePath());
        Image image4 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/4.png").toAbsolutePath());
        Image image5 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/5.png").toAbsolutePath());
        Image image6 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizard/6.png").toAbsolutePath());

        fly.add(image1);
        fly.add(image2);
        fly.add(image3);
        fly.add(image4);
        fly.add(image5);
        fly.add(image6);

        return fly;
    }

    private ArrayList<Image> addDeathImages(){
        ArrayList<Image> death = new ArrayList<>();


        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/1.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/2.png").toAbsolutePath());
        Image image3 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/3.png").toAbsolutePath());
        Image image4 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/4.png").toAbsolutePath());
        Image image5 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/5.png").toAbsolutePath());
        Image image6 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardDeath/6.png").toAbsolutePath());

        death.add(image1);
        death.add(image2);
        death.add(image3);
        death.add(image4);
        death.add(image5);
        death.add(image6);

        return death;
    }
}
