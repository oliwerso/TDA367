package game;

import game.controller.HomeController;
import game.controller.ScreenController;
import game.model.LevelManager;
import game.service.*;
import game.view.HomeView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class Game extends Application{

    @Override
    public void start(Stage stage)  throws IOException, InterruptedException {
        GameSettings.setScreenScale(3);

        LevelManager levelManager = new LevelManager();

        ScreenController controller = new ScreenController(stage,levelManager);
        controller.showHomeScreen();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
