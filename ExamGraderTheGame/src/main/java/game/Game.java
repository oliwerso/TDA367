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
        stage.setTitle("ExamGraderTheGame");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
