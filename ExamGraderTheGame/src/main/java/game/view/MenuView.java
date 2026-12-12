package game.view;

import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

public class MenuView extends Pane {
    private Sprite continueButton;
    private Sprite levelButton;
    private Sprite quitButton;

    public MenuView(){
        createBackground();
        createMenu();
        createContinueButton();
        createLevelButton();
        createQuitButton();

    }
    private void createBackground(){
        SpriteSheet sheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        Sprite background = new Sprite(sheet);
        background.setPosition(0,-GameSettings.getScreenHeightOffset());
        getChildren().add(background);
    }
    private void createMenu(){
        SpriteSheet sheet = new SpriteSheet("menu.png",300,200);
        Sprite menu = new Sprite(sheet);
        menu.setPosition(90,40);
        getChildren().add(menu);
    }
    private void createContinueButton(){
        SpriteSheet sheet = new SpriteSheet("continue.png",82,33);
        continueButton = new Sprite(sheet);
        continueButton.setPosition(285,183);
        getChildren().add(continueButton);

    }
    private void createLevelButton(){
        SpriteSheet sheet = new SpriteSheet("levels.png",82,33);
        levelButton = new Sprite(sheet);
        levelButton.setPosition(200,183);
        getChildren().add(levelButton);

    }
    private void createQuitButton(){
        SpriteSheet sheet = new SpriteSheet("quit.png",82,33);
        quitButton = new Sprite(sheet);
        quitButton.setPosition(115,183);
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
