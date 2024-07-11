package org.example.game.Model.Tower;

import javafx.scene.image.Image;

import java.util.ArrayList;

public class DwarvenBombard extends Tower {

    public DwarvenBombard(int destructionPower , int cost , int range){
        super(destructionPower, cost, range);
    }

    @Override
    public ArrayList<Image> addTowerImages() {
        return null;
    }
}
