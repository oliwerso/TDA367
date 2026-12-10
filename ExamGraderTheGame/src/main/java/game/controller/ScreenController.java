package game.controller;

import game.model.*;
import game.view.*;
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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ScreenController implements ScreenNavigator{

    private final Stage stage;
    private final Scene scene;
    private final StackPane root = new StackPane();
    private LevelManager levelManager;

    public ScreenController(Stage stage, LevelManager levelManager) {
        this.stage = stage;
        this.levelManager = levelManager;

        root.setStyle("-fx-background-color: black;");
        scene = new Scene(root, GameSettings.getScreenWidth(), GameSettings.getScreenHeight());

        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        this.stage.setX(bounds.getMinX());
        this.stage.setY(bounds.getMinY());
        scene.setCursor(CursorSprite.getDEFAULT());
        Media.loop("BackgroundMain.mp3");
        Media.setVolume("BackgroundMain.mp3",0.5);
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
        Media.play("click.mp3");
        // TODO flytta senare. endast för test.
        LocalDate date1 = LocalDate.of(2026, 12, 5);
        String studentId = "MVE554-HUR-765";
        CoverSheet coverSheet = new CoverSheet(List.of(true, true, true, false), 4, true, true, studentId, date1);
        List<AnswerSheet> answers = new ArrayList<>();
        for(int i = 1; i<4;i++) {
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setAnonymousCode(studentId);
            answerSheet.setAnswer("4" + i);
            answerSheet.setPageNumber(i);
            answerSheet.setQuestionNumber(i);
            answers.add(answerSheet);
        }

        Exam exam = new Exam(coverSheet, answers, date1, ExamType.MATH);

        ExamView examView = new ExamView(exam);
        MenuView menuView = new MenuView();
        GameView view = new GameView(examView,menuView);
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
