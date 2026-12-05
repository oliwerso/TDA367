package game.view;

import game.model.AnswerSheet;
import game.model.CoverSheet;
import game.model.Exam;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ComputerView extends Pane {
    private Sprite backgroundSprite;
    private final Font font10;
    private final Font font8;

    public ComputerView(){
        font10= Font.fromTtf("Pixellari.ttf",10,8,11);
        font8= Font.fromTtf("PressStart2P.ttf",6,5,8); // 8px minsta möjliga
        createBackground();
        createComputer();
    }

    private void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createComputer() {
        SpriteSheet computerSheet = new SpriteSheet("computerPage.png", 460, 250);
        Sprite computer = new Sprite(computerSheet);
        computer.setPosition(20, 40 - GameSettings.getScreenHeightOffset());
        Draggable.enable(computer, Color.WHITE);

        getChildren().add(computer);
    }

    public Sprite getBackgroundSprite() {
        return backgroundSprite;
    }
}
