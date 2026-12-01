package game.service;

import javafx.scene.paint.Color;

public class Holdable {
    public static void enable(Sprite sprite, Runnable startAction, Runnable stopAction) {
        enable(sprite, startAction, stopAction, null);
    }

    public static void enable(Sprite sprite, Runnable startAction, Runnable stopAction, Color outline) {
        sprite.setOnMousePressed(e -> startAction.run());
        sprite.setOnMouseReleased(e -> stopAction.run());
        Highlight.enableHighlight(sprite, outline);
    }

    public static void disable(Sprite sprite) {
        sprite.setOnMousePressed(null);
        sprite.setOnMouseReleased(null);
        Highlight.disableHighlight(sprite);
    }
}
