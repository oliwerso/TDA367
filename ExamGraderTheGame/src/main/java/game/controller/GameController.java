package game.controller;

import game.model.*;
import game.model.progress.GameProgress;
import game.model.progress.LevelProgress;
import game.service.Clickable;
import game.service.Draggable;
import game.model.progress.GameProgressService;
import game.view.GameView;
import javafx.scene.paint.Color;

import java.io.IOException;
import game.service.Sprite;
import game.service.StopWatch;
import game.view.GameView;
import javafx.scene.paint.Color;

import java.util.List;
import java.sql.Time;

public class GameController {
    private final GameView view;
    private final ScreenNavigator screenNavigator;
    private final GameModel gameModel;
    private final LevelManager levelManager;
    private final GameProgress gameProgress;
    private final GameProgressService gameProgressService;
    private final ExamController examController;
    private final CheckListController checkListController;
    private final StopWatch stopWatch;
    private final ComputerController computerController;
    private boolean stamped = false;
    private boolean submittingExam = false;

    public GameController(ScreenNavigator screenNavigator, GameModel gameModel, GameView view, LevelManager levelManager, GameProgress gameProgress, GameProgressService gameProgressService){
        this.stopWatch = new StopWatch();
        stopWatch.start();
        this.screenNavigator = screenNavigator;
        this.gameModel = gameModel;
        this.view = view;
        examController = new ExamController(view.getExamView());
        checkListController = new CheckListController(view.getCheckListView());
        computerController = new ComputerController(view.getComputerView(), gameModel.getStudentAsStrings(), gameModel.getQuestionsAsString(), view::closeComputerView);
        this.levelManager = levelManager;
        this.gameProgress = gameProgress;
        this.gameProgressService = gameProgressService;
        setUpListeners();
        updateExamViewCloseButtonListener();
    }

    private void setUpListeners(){
        //Exam clicked
        Clickable.enable(view.getExamSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        //CheckList clicked
        Clickable.enable(view.getCheckListSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        // Lamp clicked
        Clickable.enable(view.getToggleLightSprite(), ()-> view.toggleLight(), Color.WHITE);
        //Computer clicked
        Clickable.enable(view.getComputerSprite(),()-> view.createComputerView(), Color.WHITE);
        //Stamps Draggable
        Clickable.enable(view.getFailStampSprite(),()-> stampExam(StampType.FAILED),Color.WHITE);
        Clickable.enable(view.getPassStampSprite(),()->stampExam(StampType.PASSED),Color.WHITE);
        //Pen draggable
        Draggable.enable(view.getPenSprite(),Color.WHITE);
        //Submit exam clicked
        Clickable.enable(view.getSubmitExamButton(),this::updateCurrentExam, Color.WHITE);
        //menu clicked
        Clickable.enable(view.getMenuButton(), () -> {stopWatch.pause(); view.createMenuView(); },Color.WHITE);
        // in menu, Continue clicked
        Clickable.enable(view.getMenuView().getContinueButton(),() -> {stopWatch.resume(); view.closeMenuView();}, Color.WHITE);
        // in menu, levels clicked
        Clickable.enable(view.getMenuView().getLevelButton(), screenNavigator::showLevelScreen, Color.WHITE); // Behöver mer logik bakom
        // in menu, quit clicked
        Clickable.enable(view.getMenuView().getQuitButton(), screenNavigator::showHomeScreen,Color.WHITE); // Behöver mer logik
    }
    private void updateExamViewCloseButtonListener(){
        // ExamView closeButton clicked - close examView and checklistView
        Clickable.enable(view.getExamView().getCloseViewButton(), view::closeExamAndCheckList, Color.WHITE);

    }

    private void updateCurrentExam() {

        if (submittingExam) {
            return;
        }

        // Check that checklist is complete and exam is stamped
        if (gameModel.getPlayerStamp() == null) {
            view.showErrorMessage("EXAM NOT GRADED!");
            return;
        }
        if (!gameModel.canSubmitCurrentExam()) {
            view.showErrorMessage("CHECKLIST NOT COMPLETED!");
            return;
        }
        submittingExam = true;

        // Animate current exam out of the screen
        view.animateExamOut(() -> {

            gameModel.reportExamTaskResult();
            view.updateExamPaperStack(gameModel.getRemainingExamsAfterCurrent(), gameModel.getTotalExamCount());
            // Check if there are more exams
            if (!gameModel.nextExam()) {
                finishGame();
                return;
            }

            // Update to next exam
            view.getExamView().updateExam(gameModel.getCurrentExam());
            view.getCheckListView().updateCheckList(gameModel.getCurrentCheckList());

            // Reset visual objects
            view.resetExamSprite();

            // Update listeners
            checkListController.updateListners();
            examController.reset();
            examController.updateListener();

            updateExamViewCloseButtonListener();

            submittingExam = false;
        });
    }

    private void stampExam(StampType stampType){
        if (gameModel.getPlayerStamp() != null) {
            return;
        }
        gameModel.stampCurrentExam(stampType);
        view.showStampAnimation(stampType);
    }

    private void finishGame(){
        stopWatch.stop();
        int playerScore = gameModel.getPlayerScore();
        int maxScore = gameModel.getMaxScore();
        levelManager.updateLevelResult(gameModel.getCurrentLevelNumber(),playerScore, maxScore, stopWatch.getTimeElapsedSeconds());

        try {
            gameProgressService.saveProgress(gameProgress);
        } catch (IOException e) {
            e.printStackTrace();
        }

        LevelProgress lp = levelManager.getGameProgress().getLevelProgress(gameModel.getCurrentLevelNumber());
        view.getLevelInfoView().showLevel(gameModel.getCurrentLevelNumber() ,lp, false);
        Clickable.enable(view.getLevelInfoView().getStartLevel(), screenNavigator::showLevelScreen, Color.WHITE);
    }
}
