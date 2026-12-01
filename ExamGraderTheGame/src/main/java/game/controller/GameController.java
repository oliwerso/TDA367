package game.controller;

import game.service.Clickable;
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
        Clickable.enable(view.getExamSprite(),()-> view.createExamView());
        Clickable.enableHighlight(view.getExamSprite(), Color.WHITE);

        Clickable.enable(view.getExamView().getBackgroundSprite(), ()-> view.closeExamView());
    }
}
