package game;

import game.controller.HomeController;
import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import game.view.HomeView;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class Game extends Application{

    @Override
    public void start(Stage stage) {
        GameSettings.setScreenScale(3);

        HomeView homeView = new HomeView();
        HomeController homeController = new HomeController(homeView);

        stage.setScene(new Scene(
                homeView,
                GameSettings.getScreenWidth() * GameSettings.getScreenScale(),
                GameSettings.getScreenHeight() * GameSettings.getScreenScale()
        ));

        stage.setTitle("ExamGraderTheGame");
        stage.setMaximized(true);
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
