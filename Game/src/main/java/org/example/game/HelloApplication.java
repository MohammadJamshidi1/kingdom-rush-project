package org.example.game;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Map.GameMap;
import org.example.game.Model.Raider.Bee;
import org.example.game.View.HelloController;
import org.example.game.View.LoginController;
import org.example.game.View.Map1Controller;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        LoginController.stage = stage;
        HelloController.stage = stage;
        Map1Controller.stage = stage;
        RaiderController.stage = stage;
//        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/Map1.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/authentication/LoginSignupPage.fxml"));
//        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pages/HomePage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Start");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        ArrayList<GameMap> maps = new ArrayList<>();
        ArrayList<Integer> towersX = new ArrayList<>();
        ArrayList<Integer> towersY = new ArrayList<>();
        ArrayList<ArrayList<RaiderController>> waves = new ArrayList<>();
         // map 1


        towersX.add(620);
        towersY.add(290);

        towersX.add(500);
        towersY.add(350);

        towersX.add(620);
        towersY.add(450);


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

        GameMap gameMap = new GameMap(towersX , towersY , waves , 1300 , 570 , 200);
        maps.add(gameMap);

        Map1Controller.map = gameMap;
        launch();
    }
}