package game.view;

import game.model.Level;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;


public class LevelSelectView extends Pane {
    private final SpriteSheet sheet = new SpriteSheet("LevelSelect.png", 220, 160);
    private final SpriteSheet closeSpriteSheet  = new SpriteSheet("CloseLevelSelect.png", 17, 18);
    private final SpriteSheet startLevelSheet  = new SpriteSheet("LevelSelectPlay.png", 27, 27);
    private final Font font = Font.fromTtf("AngryBirdsPixela.ttf", 32, 32,32);
    private Sprite levelSelect;
    private Sprite closeButton;
    private TextSprite levelName;
    private Sprite startLevel;

    public void showLevel(Level level) {
        hide();

        levelSelect = new Sprite(sheet);
        levelSelect.setPosition(130, 55);
        getChildren().add(levelSelect);

        showCloseButton();
        showLevelName();
        showStartLevel();
    }

    public void hide() {
        if (levelSelect != null) {
            getChildren().remove(levelSelect);
            levelSelect = null;
        }

        if (closeButton != null) {
            getChildren().remove(closeButton);
            closeButton = null;
        }

        if (levelName != null) {
            getChildren().remove(levelName);
            levelName = null;
        }

        if (startLevel != null) {
            getChildren().remove(startLevel);
            startLevel = null;
        }
    }

    public void showCloseButton(){
        closeButton = new Sprite(closeSpriteSheet);
        closeButton.setPosition(320, 70);
        Clickable.enable(closeButton, this::hide, Color.WHITE);
        getChildren().add(closeButton);
    }

    public void showLevelName(){
        levelName = new TextSprite(font, "Tutorial:");
        levelName.setPosition(145, 170);
        getChildren().add(levelName);
    }

    public void showStartLevel(){
        startLevel = new Sprite(startLevelSheet);
        startLevel.setPosition(310, 170);
        getChildren().add(startLevel);
    }

    public Sprite getStartLevel(){
        return startLevel;
    }
}
