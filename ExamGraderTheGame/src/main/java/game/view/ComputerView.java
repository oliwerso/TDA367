package game.view;

import game.service.ScrollWindow;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class ComputerView extends Pane {
    private Sprite backgroundSprite;
    private Sprite computer;
    private Sprite closeButton;
    private ScrollWindow window;
    private Sprite mouse;

    public ComputerView(){
        createBackground();
        createComputer();
        createMouse();
    }

    private void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createComputer() {
        SpriteSheet computerSheet = new SpriteSheet("computerPage.png", 292, 232);
        computer = new Sprite(computerSheet);
        computer.setPosition(105, 60 - GameSettings.getScreenHeightOffset());

        SpriteSheet closeButtonSheet = new SpriteSheet("closeWindow.png", 10, 10);
        closeButton = new Sprite(closeButtonSheet);
        closeButton.setPosition(365, 34);


        SpriteSheet windowBackground = new SpriteSheet("computerBackground.png", 259, 193);
        window = new ScrollWindow(windowBackground, 0);
        window.setPosition(117, 85 - GameSettings.getScreenHeightOffset());

        Font font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf", 8,8,8);
        for (int i = 0; i <= 50; i++){
            TextSprite text = new TextSprite(font, "TDA367-122-085");
            text.setFill(Color.BLACK);
            window.add(text, 4, 4 + i*12);
        }

        getChildren().add(window);
        getChildren().add(window.getLayer());
        getChildren().add(computer);
        getChildren().add(closeButton);
    }

    private void createMouse(){
        SpriteSheet spriteSheet = new SpriteSheet("mouse.png", 69, 52);
        mouse = new Sprite(spriteSheet);
        mouse.setPosition(400, 200);
        getChildren().add(mouse);
    }

    public Sprite getBackgroundSprite() {
        return backgroundSprite;
    }

    public Sprite getComputerSprite() {
        return computer;
    }

    public Sprite getCloseButton() {
        return closeButton;
    }

    public ScrollWindow getWindow() {
        return window;
    }

    public Sprite getMouse() {
        return mouse;
    }
}
