package game.controller;

import com.almasb.fxgl.audio.Music;
import game.model.*;
import game.service.GameSettings;
import game.view.ExamView;
import game.view.GameView;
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

import java.util.ArrayList;
import java.util.List;

public class ScreenController implements ScreenNavigator {

    private final Stage stage;
    private final Scene scene;
    private final StackPane root = new StackPane();
    private LevelManager levelManager;

    public ScreenController(Stage stage, LevelManager levelManager) {
        this.stage = stage;
        this.levelManager = levelManager;

        root.setStyle("-fx-background-color: black;");
        scene = new Scene(root, GameSettings.getScreenWidth(), GameSettings.getScreenHeight());
        scene.setCursor(CursorSprite.getDEFAULT());
        Media.loop("BackgroundMain.mp3");
        Media.setVolume("BackgroundMain.mp3",0.5);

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

    public void showGameScreen(){
        // TODO flytta senare. endast för test.
        Media.play("click.mp3");
        String answer = "Solution:\n\t2x+6=14\n\t2x=14-6=8\n\tx =8/2=4";
        CoverSheet coverSheet = new CoverSheet(4,4,true,true,"MVE554-SPD-765");
        List<AnswerSheet> answers = new ArrayList<>();
        for(int i = 1; i<5;i++) {
            AnswerSheet answerSheet = new AnswerSheet("MVE554-SPD-765", answer + (i - 1), i, i);
            answers.add(answerSheet);
        }
        Exam exam = new Exam(coverSheet,answers, ExamStatus.PENDING, ExamType.MATH);

        ExamView examView = new ExamView(exam);
        GameView view = new GameView(examView);
        ExamController examC = new ExamController(exam,examView);
        GameController controller = new GameController(this, view);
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
