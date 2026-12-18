package game.controller;


import game.model.LevelManager;
import game.service.Clickable;
import game.view.LevelView;
import javafx.scene.paint.Color;
import game.service.Holdable;


public class LevelController {
    private final LevelView view;
    private final LevelManager levelManager;
    private final ScreenNavigator screenNavigator;

    public LevelController(ScreenNavigator screenNavigator,LevelView view, LevelManager levelManager){
        this.view = view;
        this.levelManager = levelManager;
        this.screenNavigator = screenNavigator;
        setUpListeners();
    }
    private void setUpListeners(){
        // level cirkel
        for (int i = 0; i<9; i++) {
            int levelNum= i+1;
            Clickable.enable(view.getLevelCircle(i), () -> screenNavigator.showGameScreen(levelNum), Color.WHITE);
        }
           // Scrolling
    Holdable.enable(view.getLeftArrow(),
        () -> view.startScrolling(-1),
        () -> view.stopScrolling());

    Holdable.enable(view.getRightArrow(),
        () -> view.startScrolling(1),
        () -> view.stopScrolling());
    }
    
}
