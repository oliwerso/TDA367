package game.service;

import javafx.scene.Cursor;
import javafx.scene.paint.Color;

public final class Clickable {
    public static void enable(Sprite sprite, Runnable action) {
        enable(sprite, action, null);
    }

    public static void enable(Sprite sprite, Runnable action, Color outline) {
        sprite.setOnMouseClicked(e -> action.run());
        enableHighlight(sprite, outline);
    }

    public static void disable(Sprite sprite) {
        sprite.setOnMouseClicked(null);
        disableHighlight(sprite);
    }

    public static void enableHighlight(Sprite sprite, Color outline){
        sprite.setOnMouseEntered(e -> {
            sprite.setOutline(outline);
            sprite.setCursor(Cursor.HAND);
        });
        sprite.setOnMouseExited(e -> {
            sprite.setOutline(null);
            sprite.setCursor(Cursor.DEFAULT);
        });
    }

    public static void disableHighlight(Sprite sprite){
        sprite.setOnMouseEntered(null);
        sprite.setOnMouseExited(null);
        sprite.setOutline(null);
        sprite.setCursor(Cursor.DEFAULT);
    }
}