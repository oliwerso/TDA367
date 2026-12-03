package game.controller;

import game.model.LevelManager;
import game.service.CursorSprite;
import game.service.GameSettings;
import game.service.Media;
import game.view.HomeView;
import game.view.LevelView;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class ScreenController implements ScreenNavigator {

    private final Stage stage;
    private final Scene scene;
    private final StackPane root = new StackPane();
    private LevelManager levelManager;

    public ScreenController(Stage stage, LevelManager levelManager) {
        this.stage = stage;
        this.levelManager = levelManager;

        scene.setCursor(CursorSprite.getDEFAULT());
        Media.loop("BackgroundMain.mp3");
        Media.setVolume("BackgroundMain.mp3",0.5);

        root.setStyle("-fx-background-color: black;");
        scene = new Scene(root, GameSettings.getScreenWidth(), GameSettings.getScreenHeight());

        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        this.stage.setX(bounds.getMinX());
        this.stage.setY(bounds.getMinY());

        this.stage.setTitle("ExamGraderTheGame");
        this.stage.setScene(scene);
        this.stage.show();
        
    }

    public void showHomeScreen() {
        HomeView view = new HomeView();
        HomeController homeController = new HomeController(this, view);

        show(view);
    }

    public void showLevelScreen() {
        Media.play("click.mp3");
        LevelView view = new LevelView();
        LevelController levelController = new LevelController(this, view, levelManager);

        show(view);
    }

    private void show(Pane view) {
        int screenWidth = GameSettings.getBaseWidth() * GameSettings.getScreenScale();
        int screenHeight = GameSettings.getBaseHeight() * GameSettings.getScreenScale();
        view.setMinSize(screenWidth, screenHeight);
        view.setPrefSize(screenWidth, screenHeight);
        view.setMaxSize(screenWidth, screenHeight);
        root.getChildren().setAll(view);
    }
}