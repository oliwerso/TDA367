package game.controller;

import game.service.Clickable;
import game.service.Draggable;
import game.view.GameView;
import javafx.scene.paint.Color;

public class GameController {
    private GameView view;
    private ScreenNavigator screenNavigator;

    public GameController(ScreenNavigator screenNavigator,GameView view){
        this.screenNavigator = screenNavigator;
        this.view = view;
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
        Draggable.enable(view.getFailStampSprite(),Color.WHITE);
        Draggable.enable(view.getPassStampSprite(),Color.WHITE);


    }
}
