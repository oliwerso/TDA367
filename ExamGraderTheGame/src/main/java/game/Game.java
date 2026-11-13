package game;

import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class Game extends Application{

    @Override
    public void start(Stage stage)  throws IOException, InterruptedException {
        GameSettings.setScreenScale(5);
        Pane screen = new Pane();
        stage.setScene(new Scene(screen, GameSettings.getScreenWidth(), GameSettings.getScreenHeight()));

        // Animation test
        SpriteSheet spriteSheet = new SpriteSheet("pixil-frame-0.png", 32, 32)
                .define("smile", 0, 1000)
                .define("frown", 1, 50);
        Sprite smiley = new Sprite(spriteSheet,"frown");
        smiley.setPosition(30, 30);
        screen.getChildren().add(smiley);
        smiley.loop();
        stage.setTitle("ExamGraderTheGame");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
