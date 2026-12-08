package game.controller;

import game.model.Exam;
import game.model.ExamStatus;
import game.service.Clickable;
import game.service.Draggable;
import game.service.Sprite;
import game.view.GameView;
import javafx.scene.paint.Color;

public class GameController {
    private Exam exam;
    private GameView view;
    private ScreenNavigator screenNavigator;

    public GameController(ScreenNavigator screenNavigator,GameView view, Exam exam){
        this.screenNavigator = screenNavigator;
        this.view = view;
        this.exam = exam;
        setUpListeners();
    }

    private void setUpListeners(){
        //Exam clicked
        Clickable.enable(view.getExamSprite(),()-> view.createExamView(),Color.WHITE);
        // ExamView background clicked
        Clickable.enable(view.getExamView().getBackgroundSprite(), ()-> view.closeExamView());
        // Lamp clicked
        Clickable.enable(view.getToggleLightSprite(), ()-> view.toggleLight(), Color.WHITE);
        //Computer clicked
        Clickable.enable(view.getComputerSprite(),()-> view.createComputerView(), Color.WHITE);
        //Stamps Draggable
        Clickable.enable(view.getFailStampSprite(),this:: stampExamFailed,Color.WHITE);
        Clickable.enable(view.getPassStampSprite(),this:: stampExamPassed,Color.WHITE);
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
// Todo examstatus fixed läge, lägg till playerAnswer
    private void stampExamFailed(){
        if(exam.getExamStatus() == ExamStatus.PENDING){
            exam.setExamStatus(ExamStatus.FAILED);
            view.showStampAnimation(view.getFailStampSprite());
        }
    }

    private void stampExamPassed(){
        if(exam.getExamStatus() == ExamStatus.PENDING){
            exam.setExamStatus(ExamStatus.PASSED);
            view.showStampAnimation(view.getPassStampSprite());
        }
    }


}
