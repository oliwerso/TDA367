package game;

import game.controller.ScreenController;
import game.model.*;
import game.service.*;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;


public class Game extends Application{

    @Override
    public void start(Stage stage){
        GameSettings.setScreenScale(3);

        LevelManager levelManager = new LevelManager();

        ScreenController controller = new ScreenController(stage,levelManager);
        controller.showHomeScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
