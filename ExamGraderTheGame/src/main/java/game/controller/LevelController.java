package game.controller;

import game.model.LevelManager;
import game.service.Clickable;
import game.view.LevelView;

public class LevelController {
    private LevelView view;
    private LevelManager levelManager;

    public LevelController(LevelView view, LevelManager levelManager){
        this.view = view;
        this.levelManager = levelManager;
        setUpListners();
    }

    private void setUpListners(){
        // level cirkel
        for (int i = 0; i<9; i++) {
            int levelNum= i+1;
            Clickable.enable(view.getLevelCircle(i), () -> levelManager.tryStartLevel(levelNum));
        }
    }

    public LevelView getView(){
        return view;
    }






}
