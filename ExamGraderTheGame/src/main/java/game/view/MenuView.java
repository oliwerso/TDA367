package game.view;

import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

public class MenuView extends Pane {
    private Sprite continueButton;
    private Sprite levelButton;
    private Sprite quitButton;

    public MenuView(){
        createBackground();
        createContinueButton();
        createLevelButton();
        createQuitButton();

    }
    private void createBackground(){
        SpriteSheet sheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        Sprite background = new Sprite(sheet);
        background.setPosition(0,0);
        getChildren().add(background);
    }
    private void createContinueButton(){
        SpriteSheet sheet = new SpriteSheet("gameContinueButton.png",212,49);
        continueButton = new Sprite(sheet);
        continueButton.setPosition(129,100);
        getChildren().add(continueButton);

    }
    private void createLevelButton(){
        SpriteSheet sheet = new SpriteSheet("gameLevelsButton.png",212,49);
        levelButton = new Sprite(sheet);
        levelButton.setPosition(129,150);
        getChildren().add(levelButton);

    }
    private void createQuitButton(){
        SpriteSheet sheet = new SpriteSheet("gameQuitButton.png",212,49);
        quitButton = new Sprite(sheet);
        quitButton.setPosition(129,200);
        getChildren().add(quitButton);

    }

    public Sprite getContinueButton() {
        return continueButton;
    }

    public Sprite getLevelButton() {
        return levelButton;
    }

    public Sprite getQuitButton() {
        return quitButton;
    }
}
