package game.controller;

import game.model.Level;
import game.model.LevelManager;
import game.model.progress.LevelProgress;
import game.service.Clickable;
import game.service.Highlight;
import game.view.LevelView;
import javafx.scene.paint.Color;

public class LevelController {
    private final LevelView view;
    private final LevelManager levelManager;
    private final ScreenNavigator screenNavigator;

    public LevelController(ScreenNavigator screenNavigator, LevelView view, LevelManager levelManager){
        this.view = view;
        this.levelManager = levelManager;
        this.screenNavigator = screenNavigator;
        setUpListeners();
    }

    public void setUpListeners(){
        Clickable.enable(view.getReturnHomeButton(),screenNavigator::showHomeScreen,Color.WHITE);
        for (Level level: levelManager.getLevels()) {
            if(!level.getIsLocked()){
                Clickable.enable(view.getLevelCircle(level.getLevelNumber() - 1), () -> {
                    LevelProgress lp = levelManager.getGameProgress().getLevelProgress(level.getLevelNumber());
                    view.getLevelSelectView().showLevel(level.getLevelNumber() ,lp);
                    Clickable.enable(view.getLevelSelectView().getStartLevel(), () -> screenNavigator.showGameScreen(level.getLevelNumber()), Color.WHITE);
            });
            }
        }
    }

}
