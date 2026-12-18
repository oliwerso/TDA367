package game.controller;

import game.model.Level;
import game.model.LevelManager;
import game.model.progress.LevelProgress;
import game.service.Clickable;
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
                enableLevelSelect(level);
            }
        }
    }

    public void enableLevelSelect(Level level){
        Clickable.enable(view.getLevelCircle(level.getLevelNumber() - 1), () -> {
            LevelProgress lp = levelManager.getGameProgress().getLevelProgress(level.getLevelNumber());
            view.getLevelInfoView().showLevel(level.getLevelNumber() ,lp, true);
            Clickable.enable(view.getLevelInfoView().getStartLevel(), () -> screenNavigator.showGameScreen(level.getLevelNumber()), Color.WHITE);
        }, Color.WHITE);
    }
}
