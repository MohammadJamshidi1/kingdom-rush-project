package org.example.game.Model.Tower;


import javafx.scene.image.Image;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Setter
@Getter
abstract public class Tower {

    private int destructionPower;
    private int cost;
    private int range;

    private ArrayList<Image> towerImages;
    public Tower(int destructionPower , int cost , int range){
        this.destructionPower = destructionPower;
        this.cost = cost;
        this.range = range;
    }

}
