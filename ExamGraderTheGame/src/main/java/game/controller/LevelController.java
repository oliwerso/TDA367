package game.controller;

import game.model.Level;
import game.model.LevelManager;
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
    private void setUpListeners() {
        for (int i = 0; i < 9; i++) {
            int levelNum = i + 1;
            Level level = levelManager.getLevel(levelNum);
            Clickable.enable(view.getLevelCircle(i),
                    () -> {
                view.getLevelSelectView().showLevel(level);
                Clickable.enable(view.getLevelSelectView().getStartLevel(), () -> screenNavigator.showGameScreen(levelNum), Color.WHITE);
            });
        }
    }

}
