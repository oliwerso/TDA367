package game.controller;

import game.model.*;
import game.view.*;
import game.service.CursorSprite;
import game.service.GameSettings;
import game.service.Media;
import game.view.HomeView;
import game.view.LevelView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    public void showGameScreen(){
        // TODO flytta senare. endast för test.
        LocalDate date1 = LocalDate.of(2026, 12, 5);
        CoverSheet coverSheet = new CoverSheet(4,4,true,true,"MVE554-HUR-765",date1);
        List<AnswerSheet> answers = new ArrayList<>();
        for(int i = 1; i<4;i++) {
            AnswerSheet answerSheet = new AnswerSheet("MVE554-HUR-765", "4"+ i, i, i);
            answers.add(answerSheet);
        }

        Exam exam = new Exam(coverSheet,answers, ExamStatus.PENDING,date1, ExamType.MATH);

        ExamView examView = new ExamView(exam);
        GameView view = new GameView(examView);
        ExamController examC = new ExamController(exam,examView);
        GameController controller = new GameController(this, view);
        scene.setRoot(view);
    }

}
