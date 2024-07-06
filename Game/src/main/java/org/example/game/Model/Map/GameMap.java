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

    public GameMap(ArrayList<Integer> towersX , ArrayList<Integer> towersY, double finishX , double finishY , int coins){
        this.towersX = towersX;
        this.towersY = towersY;
        this.paths = new ArrayList<>();
        this.finishX = finishX;
        this.finishY = finishY;
        this.waves = new ArrayList<>();
        this.coins = coins;
        addWaves();
        addTowerLocations();
    }


    private void addTowerLocations(){
        towersX.add(620);
        towersY.add(230);

        towersX.add(540);
        towersY.add(260);

        towersX.add(620);
        towersY.add(400);

    }

    private void addWaves(){
        // wave 1
        ArrayList<RaiderController> wave1 = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Bee bee = new Bee(4 , 5 , 20);
            RaiderController controller = new RaiderController(bee);
            wave1.add(controller);
        }

        // wave 2
        ArrayList<RaiderController> wave2 = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Bee bee = new Bee(4 , 5 , 20);
            RaiderController controller = new RaiderController(bee);
            wave2.add(controller);
        }

        // wave 3
        ArrayList<RaiderController> wave3 = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            Bee bee = new Bee(4 , 5 , 20);
            RaiderController controller = new RaiderController(bee);
            wave3.add(controller);
        }
        // wave 4
        ArrayList<RaiderController> wave4 = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            Bee bee = new Bee(4 , 5 , 20);
            RaiderController controller = new RaiderController(bee);
            wave4.add(controller);
        }

        waves.add(wave1);
        waves.add(wave2);
        waves.add(wave3);
        waves.add(wave4);
    }
}
