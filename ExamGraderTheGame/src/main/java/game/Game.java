package game;

import game.controller.LevelController;
import game.model.LevelManager;
import game.service.*;
import game.view.LevelView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class Game extends Application{

    @Override
    public void start(Stage stage)  throws IOException, InterruptedException {
        GameSettings.setScreenScale(3);
        Pane screen = new Pane();

        LevelView level = new LevelView();
        LevelManager levelManager = new LevelManager();
        LevelController levelController = new LevelController(level, levelManager);

        stage.setScene(new Scene(levelController.getView(), GameSettings.getScreenWidth(), GameSettings.getScreenHeight()));

        //Set up example background
        int width = GameSettings.getScreenWidth() / GameSettings.getScreenScale();
        int height = GameSettings.getScreenHeight() / GameSettings.getScreenScale();
        SpriteSheet roomSheet = new SpriteSheet("room.png", width, height)
                .define("room", 0, 100);

        Sprite room = new Sprite(roomSheet, "room");
        screen.getChildren().add(room);

        // Animation test
        SpriteSheet smileySheet = new SpriteSheet("pixil-frame-0.png", 32, 32)
                .define("smile", 0, 1000)
                .define("frown", 1, 50);
        Sprite smiley = new Sprite(smileySheet,"frown");
        smiley.setPosition(30, 30);
        level.getChildren().add(smiley);
        smiley.loop();
        Draggable.enable(smiley);

        stage.setTitle("ExamGraderTheGame");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
