package org.example.game;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Map.GameMap;
import org.example.game.Model.Raider.Bee;
import org.example.game.Model.Raider.Knight;
import org.example.game.Model.Raider.Wizard;
import org.example.game.Model.Raider.Wulf;
import org.example.game.View.HelloController;
import org.example.game.View.LoginController;
import org.example.game.View.Map1Controller;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        LoginController.stage = stage;
        HelloController.stage = stage;
        Map1Controller.stage = stage;
        RaiderController.stage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/authentication/LoginSignupPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Start");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        ArrayList<GameMap> maps = new ArrayList<>();
        ArrayList<Integer> towersX = new ArrayList<>();
        ArrayList<Integer> towersY = new ArrayList<>();
         // map 1


        towersX.add(620);
        towersY.add(290);

        towersX.add(500);
        towersY.add(350);

        towersX.add(620);
        towersY.add(450);

        ArrayList<Map<RaiderController , Integer>> map1wave = new ArrayList<>();

        Map<RaiderController , Integer> map1wave1 = new HashMap<>();
        Map<RaiderController , Integer> map1wave2 = new HashMap<>();
        Map<RaiderController , Integer> map1wave3 = new HashMap<>();
        Map<RaiderController , Integer> map1wave4 = new HashMap<>();

        RaiderController beeController = new RaiderController(new Bee(4 , 5 , 20));

        map1wave1.put(beeController , 4);
        map1wave2.put(beeController , 10);
        map1wave3.put(beeController , 16);
        map1wave4.put(beeController , 20);

        map1wave.add(map1wave1);
        map1wave.add(map1wave2);
//        map1wave.add(map1wave3);
//        map1wave.add(map1wave4);

        ImageView map1Image = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Map1.png").toAbsolutePath()));
        GameMap gameMap1 = new GameMap(towersX , towersY , map1wave , 350 , map1Image);

        maps.add(gameMap1);

        // map 2

        ArrayList<Integer> towersX2 = new ArrayList<>();
        ArrayList<Integer> towersY2 = new ArrayList<>();

        towersX2.add(880);
        towersY2.add(200);

        towersX2.add(670);
        towersY2.add(250);

        towersX2.add(580);
        towersY2.add(420);


        ArrayList<Map<RaiderController , Integer>> map2wave = new ArrayList<>();

        Map<RaiderController , Integer> map2wave1 = new HashMap<>();
        Map<RaiderController , Integer> map2wave2 = new HashMap<>();
        Map<RaiderController , Integer> map2wave3 = new HashMap<>();
        Map<RaiderController , Integer> map2wave4 = new HashMap<>();

        RaiderController wolfController = new RaiderController(new Wulf(4 , 3 , 30));

        map2wave1.put(wolfController , 1);

        map2wave2.put(wolfController , 1);
//        map2wave2.put(beeController , 5);

        map2wave3.put(wolfController , 16);

        map2wave4.put(wolfController , 15);
//        map2wave4.put(beeController , 5);

        map2wave.add(map2wave1);
        map2wave.add(map2wave2);
        map2wave.add(map2wave3);
        map2wave.add(map2wave4);

        ImageView map2Image = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Map2.png").toAbsolutePath()));
        GameMap gameMap2 = new GameMap(towersX2 , towersY2 , map2wave , 400 , map2Image);

        maps.add(gameMap2);

        // map 3

        ArrayList<Integer> towersX3 = new ArrayList<>();
        ArrayList<Integer> towersY3 = new ArrayList<>();


        towersX3.add(700);
        towersY3.add(300);

        towersX3.add(880);
        towersY3.add(440);


        towersX3.add(500);
        towersY3.add(350);



        ArrayList<Map<RaiderController , Integer>> map3wave = new ArrayList<>();

        Map<RaiderController , Integer> map3wave1 = new HashMap<>();
        Map<RaiderController , Integer> map3wave2 = new HashMap<>();
        Map<RaiderController , Integer> map3wave3 = new HashMap<>();
        Map<RaiderController , Integer> map3wave4 = new HashMap<>();

        RaiderController knight = new RaiderController(new Knight(4 , 4 , 40));

        // wave 1
        map3wave1.put(knight , 6);

        // wave 2
        map3wave2.put(knight , 8);
//        map3wave2.put(beeController , 5);
//        map3wave2.put(wolfController , 5);

        // wave 3
//        map3wave3.put(wolfController , 5);
        map3wave3.put(knight , 10);
//        map3wave3.put(beeController , 7);

        // wave 4
        map3wave4.put(knight , 20);
//        map3wave4.put(beeController , 20);

        map3wave.add(map3wave1);
        map3wave.add(map3wave2);
        map3wave.add(map3wave3);
        map3wave.add(map3wave4);

        ImageView map3Image = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Map3.png").toAbsolutePath()));
        GameMap gameMap3 = new GameMap(towersX3 , towersY3 , map3wave , 500 , map3Image);

        maps.add(gameMap3);

        // map 4

        ArrayList<Integer> towersX4 = new ArrayList<>();
        ArrayList<Integer> towersY4 = new ArrayList<>();

        towersX4.add(680);
        towersY4.add(620);


        towersX4.add(780);
        towersY4.add(790);

        towersX4.add(545);
        towersY4.add(470);



        ArrayList<Map<RaiderController , Integer>> map4wave = new ArrayList<>();

        Map<RaiderController , Integer> map4wave1 = new HashMap<>();
        Map<RaiderController , Integer> map4wave2 = new HashMap<>();
        Map<RaiderController , Integer> map4wave3 = new HashMap<>();
        Map<RaiderController , Integer> map4wave4 = new HashMap<>();

        RaiderController wizard = new RaiderController(new Wizard(4 , 5 , 50));

        // wave 1
        map4wave1.put(wizard , 6);

        // wave 2

        map4wave2.put(wizard , 10);
//        map4wave2.put(knight , 5);
//        map4wave2.put(beeController , 5);
//        map4wave2.put(wolfController , 5);

        // wave 3
//        map4wave3.put(wolfController , 5);
        map4wave3.put(wizard , 15);
//        map4wave3.put(knight , 10);
//        map4wave3.put(beeController , 7);

        // wave 4
        map4wave4.put(wizard , 20);
//        map4wave4.put(knight , 10);
//        map4wave4.put(beeController , 20);

        map4wave.add(map4wave1);
        map4wave.add(map4wave2);
        map4wave.add(map4wave3);
        map4wave.add(map4wave4);




        ImageView map4Image = new ImageView(new Image("file:" + Paths.get("src/main/resources/org/example/game/Images/Map4.png").toAbsolutePath()));

        GameMap gameMap4 = new GameMap(towersX4 , towersY4 , map4wave , 400 , map4Image);

        maps.add(gameMap4);

        Map1Controller.maps = maps;
        launch();
    }
}