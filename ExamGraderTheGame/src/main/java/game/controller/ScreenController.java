package game.controller;

import game.model.*;
import game.model.factory.ExamFactory;
import game.model.factory.StudentFactory;
import game.model.progress.GameProgress;
import game.model.progress.GameProgressService;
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

import java.util.List;


public class ScreenController implements ScreenNavigator{

    private final Stage stage;
    private final Scene scene;
    private final StackPane root = new StackPane();
    private final LevelManager levelManager;
    private final LevelConfiguration levelConfiguration;
    private final GameProgress gameProgress;
    private final GameProgressService gameProgressService;

    public ScreenController(Stage stage, LevelManager levelManager, GameProgress gameProgress, GameProgressService gameProgressService) {
        this.stage = stage;
        this.levelManager = levelManager;
        this.gameProgress = gameProgress;
        this.gameProgressService = gameProgressService;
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

        GameLevel gameLevel = levelConfiguration.configureLevel(level);// Creates a Gamelevel from Level object structure.
        List<Student> students = levelConfiguration.generateStudentsForComputer(gameLevel);
        GameModel gameModel = new GameModel(gameLevel, students, levelConfiguration.getQuestions());
        Boolean showStudentId = gameLevel.getCheckListContent().contains(RandomizationType.STUDENT_ID);
        GameView gameView = new GameView(new ExamView(gameModel.getCurrentExam()),new MenuView(),new CheckListView(gameModel.getCurrentCheckList()), new ComputerView(showStudentId));

        GameController gameController = new GameController(this,gameModel,gameView, levelManager, gameProgress, gameProgressService);

        show(gameView);
    }

    private void show(Pane view) {
        int screenWidth = GameSettings.getBaseWidth() * GameSettings.getScreenScale();
        int screenHeight = GameSettings.getBaseHeight() * GameSettings.getScreenScale();

        view.setMinSize(screenWidth, screenHeight);
        view.setPrefSize(screenWidth, screenHeight);
        view.setMaxSize(screenWidth, screenHeight);
        view.setClip(new Rectangle(screenWidth, screenHeight));

        root.getChildren().setAll(view);
    }
}
