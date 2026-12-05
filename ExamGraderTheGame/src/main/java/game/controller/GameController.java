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
        Clickable.enable(view.getExamSprite(),()-> view.createExamView(),Color.WHITE);
        // ExamView background clicked
        Clickable.enable(view.getExamView().getBackgroundSprite(), ()-> view.closeExamView());
        // Lamp clicked
        Clickable.enable(view.getToggleLightSprite(), ()-> view.toggleLight(), Color.WHITE);
        //Computer clicked
        Clickable.enable(view.getComputerSprite(),()-> view.createComputerView(), Color.WHITE);
        // ExamView background clicked
        Clickable.enable(view.getComputerView().getBackgroundSprite(), ()-> view.closeComputerView());
        //Stamps Draggable
        Draggable.enable(view.getFailStampSprite(),Color.WHITE);
        Draggable.enable(view.getPassStampSprite(),Color.WHITE);
    }
}
