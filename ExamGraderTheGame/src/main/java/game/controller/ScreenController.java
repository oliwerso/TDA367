package game.controller;

import game.model.*;
import game.model.checkItems.CheckList;
import game.model.factory.ExamFactory;
import game.model.factory.StudentFactory;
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
    private final LevelManager levelManager;
    private final LevelConfiguration levelConfiguration;

    public ScreenController(Stage stage, LevelManager levelManager) {
        this.stage = stage;
        this.levelManager = levelManager;
        levelConfiguration = new LevelConfiguration(new StudentFactory(),new ExamFactory());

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

    public void showGameScreen(int levelNumber){
        Media.play("click.mp3");

        Level level = levelManager.getLevel(levelNumber);

        GameLevel gameLevel = levelConfiguration.configureLevel(level); // Creates a Gamelevel from Level object structure.

        GameModel gameModel = new GameModel(gameLevel);

        GameView gameView = new GameView(new ExamView(gameModel.getCurrentExam()),new MenuView(),new CheckListView(gameModel.getCurrentCheckList()));

        GameController gameController = new GameController(this,gameModel,gameView);


        show(gameView);



//        // TODO flytta senare. endast för test.
//        LocalDate date1 = LocalDate.of(2026, 12, 5);
//
//        CoverSheet coverSheet = new CoverSheet(List.of(true, true, false, true),4,true,true,"MVE554-HUR-765",date1);
//        Answer answer = new Answer("Test", true);
//        List<AnswerSheet> answers = new ArrayList<>();
//        for(int i = 1; i<4;i++) {
//            AnswerSheet answerSheet = new AnswerSheet("MVE554-HUR-765", answer, i, i, true);
//            answers.add(answerSheet);
//        }
//
//        Exam exam = new Exam(coverSheet,answers, ExamStatus.PENDING, ExamType.MATH);
//
//        ExamView examView = new ExamView(exam);
//        CheckList checkList = new CheckList(exam);
//        CheckListView checkListView = new CheckListView(checkList);
//        CheckListController checkListController = new CheckListController(checkListView);
//        MenuView menuView = new MenuView();
//        GameView view = new GameView(examView,menuView,checkListView);
//        ExamController examC = new ExamController(exam,examView);
//        GameController controller = new GameController(this, view);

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
