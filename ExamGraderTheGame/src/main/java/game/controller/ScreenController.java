package game.controller;

import game.model.LevelManager;
import game.service.CursorSprite;
import game.service.GameSettings;
import game.service.Media;
import game.view.HomeView;
import game.view.LevelView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class ScreenController implements ScreenNavigator{

    private final Stage stage;
    private final Scene scene;
    private LevelManager levelManager;

    public ScreenController(Stage stage, LevelManager levelManager){
        this.stage = stage;
        this.levelManager = levelManager;
        scene = new Scene(new Pane(), GameSettings.getScreenWidth(),GameSettings.getScreenHeight());
        scene.setCursor(CursorSprite.getDEFAULT());
        Media.loop("BackgroundMain.mp3");
        Media.setVolume("BackgroundMain.mp3",0.5);
        this.stage.setTitle("ExamGraderTheGame");
        this.stage.setScene(scene);
        this.stage.show();
    }

    public void showHomeScreen(){
        HomeView view = new HomeView();
        HomeController homeController = new HomeController(this,view);

        scene.setRoot(view);
    }

    public void showLevelScreen(){
        Media.play("click.mp3");
        LevelView view = new LevelView();
        LevelController levelController = new LevelController(this, view, levelManager);
        scene.setRoot(view);
    }

}
