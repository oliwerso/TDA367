package game.service;

import javafx.scene.paint.Color;

public final class Clickable {
    private Clickable(){}

    public static void enable(BaseSprite sprite, Runnable action) {
        enable(sprite, action, null);
    }

    public static void enable(BaseSprite sprite, Runnable action, Color outline) {
        sprite.setOnMouseClicked(e -> action.run());
        Highlight.enableHighlight(sprite, outline);
    }

    public static void disable(BaseSprite sprite) {
        sprite.setOnMouseClicked(null);
        Highlight.disableHighlight(sprite);
    }
}