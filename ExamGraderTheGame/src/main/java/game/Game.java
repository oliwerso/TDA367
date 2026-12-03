package game;

import game.controller.ScreenController;
import game.model.*;
import game.service.*;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;


public class Game extends Application{

    @Override
    public void start(Stage stage){
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        GameSettings.setScreenScale(GameSettings.fitScale(bounds.getWidth(), bounds.getHeight()));
        GameSettings.setScreenWidth((int) bounds.getWidth());
        GameSettings.setScreenHeight((int) bounds.getHeight() - GameSettings.getScreenHeightOffset());


        LevelManager levelManager = new LevelManager();

        ScreenController controller = new ScreenController(stage,levelManager);
        controller.showHomeScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
