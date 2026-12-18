package game.view;

import game.model.Grade;
import game.model.progress.LevelProgress;
import game.model.progress.LevelResult;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;


public class LevelInfoView extends Pane {
    private final SpriteSheet sheet = new SpriteSheet("LevelSelect.png", 220, 160);
    private final SpriteSheet closeSpriteSheet  = new SpriteSheet("CloseLevelSelect.png", 17, 18);
    private final SpriteSheet startLevelSheet  = new SpriteSheet("LevelSelectPlay.png", 65, 25);
    private final Font font = Font.fromTtf("comic_8/comic-8.ttf", 24, 24,24);
    private final Font fontScore = Font.fromTtf("comic_8/comic-8.ttf", 12, 12,12);

    private Sprite levelSelect;
    private Sprite closeButton;
    private TextSprite levelName;
    private Sprite startLevel;
    private List<TextSprite> HiScores = new ArrayList<>();
    private TextSprite grade;

    private final SpriteSheet BG_SHEET = new SpriteSheet("gameExamViewBackground.png",480,270);
    private final Sprite BG = new Sprite(BG_SHEET);


    public void showLevel(int levelNumber, LevelProgress levelProgress, boolean showClose) {
        hide();
        createBackground();

        levelSelect = new Sprite(sheet);
        levelSelect.setPosition(130, 55);
        getChildren().add(levelSelect);

        if (showClose)
            showCloseButton();

        showLevelNumber(levelNumber);
        showStartLevel();
        showHighScore(levelProgress.getBestResults());
        showGrade(levelProgress.getBestGrade());
    }

    public void hide() {
        if (levelSelect != null) {
            getChildren().remove(levelSelect);
            levelSelect = null;
        }


        if (levelName != null) {
            getChildren().remove(levelName);
            levelName = null;
        }

        if (startLevel != null) {
            getChildren().remove(startLevel);
            startLevel = null;
        }

        if (grade != null) {
            getChildren().remove(grade);
            grade = null;
        }

        if (closeButton != null) {
            getChildren().remove(closeButton);
            closeButton = null;
        }

        for(TextSprite score : HiScores) {
            getChildren().remove(score);
            score = null;
        }

        HiScores.clear();

        getChildren().remove(BG);
    }

    public void showCloseButton(){
        closeButton = new Sprite(closeSpriteSheet);
        closeButton.setPosition(320, 70);
        Clickable.enable(closeButton, this::hide, Color.WHITE);
        getChildren().add(closeButton);
    }

    public void showLevelNumber(int levelNumber){
        levelName = new TextSprite(font, "Level " + levelNumber + ":");
        levelName.setPosition(142, 175);
        getChildren().add(levelName);
    }

    public void showHighScore(List<LevelResult> results){
        int i = 0;
        for (LevelResult result : results) {
            TextSprite text = new TextSprite(fontScore, (i + 1) + ". " + result.getTime() + "s " + " ...... " + result.getPoints() + "p");
            text.setPosition(148, 90 + (i*14));
            i += 1;
            HiScores.add(text);
        }
        getChildren().addAll(HiScores);
    }

    public void showGrade(Grade g){
        String s = String.valueOf(g.getValue());
        if (s.equals("0"))
            s = "U";
        grade = new TextSprite(font, s);
        grade.setPosition(285,106);
        getChildren().add(grade);
    }

    public void showStartLevel(){
        startLevel = new Sprite(startLevelSheet);
        startLevel.setPosition(270, 178);
        getChildren().add(startLevel);
    }

    public Sprite getStartLevel(){
        return startLevel;
    }

    private void createBackground(){
        BG.setPosition(0, 0);
        getChildren().add(BG);
    }
}
