package game;

import game.controller.ScreenController;
import game.model.*;
import game.model.progress.GameProgress;
import game.model.progress.GameProgressService;
import game.service.*;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class Game extends Application{

    @Override
    public void start(Stage stage){
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        GameSettings.setScreenScale(GameSettings.fitScale(bounds.getWidth(), bounds.getHeight()));
        GameSettings.setScreenWidth((int) bounds.getWidth());
        GameSettings.setScreenHeight((int) bounds.getHeight() - GameSettings.getScreenHeightOffset());

        stage.getIcons().add(new Image(getClass().getResourceAsStream("/game/sprites/icon.png")));

        GameProgressService gameProgressService = new GameProgressService();
        GameProgress gameProgress;
        try {
            gameProgress = gameProgressService.loadProgress();
        } catch (IOException e) {
            throw new RuntimeException("Could not load game progress", e);
        }
        LevelManager levelManager = new LevelManager(gameProgress);

        ScreenController controller = new ScreenController(stage,levelManager,gameProgress,gameProgressService);
        controller.showHomeScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
