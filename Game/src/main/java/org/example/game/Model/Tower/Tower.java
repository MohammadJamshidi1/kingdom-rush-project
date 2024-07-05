package org.example.game.Model.Tower;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
abstract public class Tower {

    private int destructionPower;
    private int cost;
    private int range;

    public Tower(int destructionPower , int cost , int range){
        this.destructionPower = destructionPower;
        this.cost = cost;
        this.range = range;
    }

}
