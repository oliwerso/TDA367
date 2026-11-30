package game;

import game.service.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Game extends Application{

    @Override
    public void start(Stage stage){
        GameSettings.setScreenScale(3);
        Pane screen = new Pane();
        stage.setScene(new Scene(screen, GameSettings.getScreenWidth(), GameSettings.getScreenHeight()));

        //Set up example background
        int width = GameSettings.getScreenWidth() / GameSettings.getScreenScale();
        int height = GameSettings.getScreenHeight() / GameSettings.getScreenScale();
        SpriteSheet roomSheet = new SpriteSheet("room.png", width, height)
                .define("room", 0, 100);

        Sprite room = new Sprite(roomSheet, "room");
        screen.getChildren().add(room);

        // Animation test
        SpriteSheet smileySheet = new SpriteSheet("pixilart-sprite.png", 34, 34)
                .define("smile", 0, 100);
        Sprite smiley = new Sprite(smileySheet,"smile");
        smiley.setPosition(30, 30);
        screen.getChildren().add(smiley);
        smiley.loop();
        Draggable.enable(smiley, Color.WHITE);

        stage.setTitle("ExamGraderTheGame");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
