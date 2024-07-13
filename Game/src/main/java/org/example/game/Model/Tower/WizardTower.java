package org.example.game.Model.Tower;

import javafx.scene.image.Image;

import java.nio.file.Paths;
import java.util.ArrayList;

public class WizardTower extends Tower {

    public WizardTower(int destructionPower , int cost , int range){
        super(destructionPower, cost, range);
        super.setTowerImages(addTowerImages());
    }


    @Override
    public ArrayList<Image> addTowerImages() {
        ArrayList<Image> tower = new ArrayList<>();

        Image image1 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardTower/mage.png").toAbsolutePath());
        Image image2 = new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/wizardTower/Wizard2.png").toAbsolutePath());

        tower.add(image1);
        tower.add(image2);

        return tower;
    }
}
