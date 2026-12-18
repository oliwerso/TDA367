package game.view;

import game.service.*;
import javafx.scene.paint.Color;

public class AnswerKeyWindow extends ComputerWindow {

    public AnswerKeyWindow(Font font, double x, double y) {
        super(font, x, y);
    }

    public void setText(String text) {
        scrollWindow.clear();
        TextSprite sprite = new TextSprite(font, text);
        sprite.setFill(Color.BLACK);
        scrollWindow.add(sprite, 4, 4);
    }
}