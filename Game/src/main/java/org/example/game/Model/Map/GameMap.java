package org.example.game.Model.Map;

import javafx.scene.shape.Path;
import lombok.Getter;
import org.example.game.Model.Raider.Bee;
import org.example.game.Model.Raider.Raider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Getter
public class GameMap {

    final private ArrayList<Integer> towersX;
    final private ArrayList<Integer> towersY;
    final private ArrayList<Path> paths;
    final private double finishX;
    final private double finishY;
    private ArrayList<Map<Raider , Integer>> waves;
    final private int coins;

    public GameMap(ArrayList<Integer> towersX , ArrayList<Integer> towersY , ArrayList<Path> paths , double finishX , double finishY , int coins){
        this.towersX = towersX;
        this.towersY = towersY;
        this.paths = paths;
        this.finishX = finishX;
        this.finishY = finishY;
        this.waves = new ArrayList<>();
        this.coins = coins;
        addWaves();
    }

    private void addWaves(){
        Bee bee = new Bee(4 , 10 , 20);
        // wave 1
        Map<Raider , Integer> wave1 = new HashMap<>();
        wave1.put(bee , 4);

        // wave 2
        Map<Raider , Integer> wave2 = new HashMap<>();
        wave2.put(bee , 10);

        // wave 3
        Map<Raider , Integer> wave3 = new HashMap<>();
        wave3.put(bee , 16);

        // wave 4
        Map<Raider , Integer> wave4 = new HashMap<>();
        wave4.put(bee , 30);

        waves.add(wave1);
        waves.add(wave2);
        waves.add(wave3);
        waves.add(wave4);
    }
}
