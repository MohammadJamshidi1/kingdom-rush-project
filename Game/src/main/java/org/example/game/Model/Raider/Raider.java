package org.example.game.Model.Raider;

import javafx.animation.Timeline;
import javafx.scene.image.Image;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
abstract public class Raider {

    private int health;
    private int speed;
    private int loot;
    private Timeline moveTimeline;
    private Timeline deathTimeline;
//    private path
    private boolean isAlive = true;

    private ArrayList<Image> walk;
    private ArrayList<Image> death;
    public Raider(int health , int speed , int loot){
        this.health = health;
        this.speed = speed;
        this.loot = loot;
    }

}
