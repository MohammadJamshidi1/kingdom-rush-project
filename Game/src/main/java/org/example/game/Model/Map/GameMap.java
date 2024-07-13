package org.example.game.Model.Map;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Path;
import lombok.Getter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Raider.Bee;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Map;

@Getter
public class GameMap {

    final private ImageView mapImage;
    final private ArrayList<Integer> towersX;
    final private ArrayList<Integer> towersY;
    final private ArrayList<Path> paths;
    final private ArrayList<Map<RaiderController , Integer>> waves;
    final private int coins;

    public GameMap(ArrayList<Integer> towersX , ArrayList<Integer> towersY, ArrayList<Map<RaiderController , Integer>> waves , int coins , ImageView mapImage){
        this.towersX = towersX;
        this.towersY = towersY;
        this.paths = new ArrayList<>();
        this.waves = waves;
        this.coins = coins;
        this.mapImage = mapImage;
    }


    public void addMapPaths(Path path){
        this.paths.add(path);
    }

}
