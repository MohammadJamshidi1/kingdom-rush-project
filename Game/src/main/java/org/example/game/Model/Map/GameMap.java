package org.example.game.Model.Map;

import javafx.scene.shape.Path;
import lombok.Getter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Raider.Bee;

import java.util.ArrayList;

@Getter
public class GameMap {

    final private ArrayList<Integer> towersX;
    final private ArrayList<Integer> towersY;
    final private ArrayList<Path> paths;
    final private double finishX;
    final private double finishY;
    final private ArrayList<ArrayList<RaiderController>> waves;
    final private int coins;

    public GameMap(ArrayList<Integer> towersX , ArrayList<Integer> towersY, ArrayList<ArrayList<RaiderController>> waves , double finishX , double finishY , int coins){
        this.towersX = towersX;
        this.towersY = towersY;
        this.paths = new ArrayList<>();
        this.finishX = finishX;
        this.finishY = finishY;
        this.waves = waves;
        this.coins = coins;
    }



}
