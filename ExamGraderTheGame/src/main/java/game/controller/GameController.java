package game.controller;

import game.model.GameModel;
import game.model.Exam;
import game.model.ExamStatus;
import game.model.StampType;
import game.service.Clickable;
import game.service.Draggable;
import game.service.Sprite;
import game.view.GameView;
import javafx.scene.paint.Color;

import java.util.List;

public class GameController {
    private final GameView view;
    private final ScreenNavigator screenNavigator;
    private final GameModel gameModel;
    private final ExamController examController;
    private final CheckListController checkListController;
    private final ComputerController computerController;
    private boolean stamped = false;

    public GameController(ScreenNavigator screenNavigator, GameModel gameModel, GameView view){
        this.screenNavigator = screenNavigator;
        this.gameModel = gameModel;
        this.view = view;
        examController = new ExamController(view.getExamView());
        checkListController = new CheckListController(view.getCheckListView());

        String key = "This is the answerkey!";
        computerController = new ComputerController(view.getComputerView(), gameModel.getStudentAsStrings(), key,view::closeComputerView);
        setUpListeners();
    }

    private void setUpListeners(){
        //Exam clicked
        Clickable.enable(view.getExamSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        //CheckList clicked
        Clickable.enable(view.getCheckListSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        // ExamView background clicked - close examView and checklistView
        Clickable.enable(view.getExamView().getBackgroundSprite(), ()-> view.closeExamAndCheckList());
        // Lamp clicked
        Clickable.enable(view.getToggleLightSprite(), ()-> view.toggleLight(), Color.WHITE);
        //Computer clicked
        Clickable.enable(view.getComputerSprite(),()-> view.createComputerView(), Color.WHITE);
        //Stamps Draggable
        Clickable.enable(view.getFailStampSprite(),()-> stampExam(StampType.FAILED),Color.WHITE);
        Clickable.enable(view.getPassStampSprite(),()->stampExam(StampType.PASSED),Color.WHITE);
        //Pen draggable
        Draggable.enable(view.getPenSprite(),Color.WHITE);
        //menu clicked
        Clickable.enable(view.getMenuButton(), ()->view.createMenuView(),Color.WHITE);
        // in menu, Continue clicked
        Clickable.enable(view.getMenuView().getContinueButton(),()-> view.closeMenuView(), Color.WHITE);
        // in menu, levels clicked
        Clickable.enable(view.getMenuView().getLevelButton(), ()-> screenNavigator.showLevelScreen(), Color.WHITE); // Behöver mer logik bakom
        // in menu, quit clicked
        Clickable.enable(view.getMenuView().getQuitButton(), ()-> screenNavigator.showHomeScreen(),Color.WHITE); // Behöver mer logik
    }

    private void updateCurrentExam(){
        gameModel.nextExam();
        view.getExamView().updateExam(gameModel.getCurrentExam());
        view.getCheckListView().updateCheckList(gameModel.getCurrentCheckList());

        checkListController.updateListners();
        examController.reset();
        examController.updateListener();

    }
    private void stampExam(StampType stampType){
        if(!stamped) {
            view.showStampAnimation(stampType);
            stamped=true;
            // TODO jämnför spelarens svar med exams examStatus- CheckListEvalution
        }
    }



}
