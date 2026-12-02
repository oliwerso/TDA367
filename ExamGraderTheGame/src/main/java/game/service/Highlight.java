package game.service;

import javafx.scene.Cursor;
import javafx.scene.paint.Color;

public final class Highlight {
    private Highlight(){}

    public static void enableHighlight(BaseSprite sprite, Color outline){
        sprite.setOnMouseEntered(e -> {
            sprite.setOutline(outline);
            sprite.setCursor(Cursor.HAND);
        });
        sprite.setOnMouseExited(e -> {
            sprite.setOutline(null);
            sprite.setCursor(Cursor.DEFAULT);
        });
    }

    public static void disableHighlight(BaseSprite sprite){
        sprite.setOnMouseEntered(null);
        sprite.setOnMouseExited(null);
        sprite.setOutline(null);
        sprite.setCursor(Cursor.DEFAULT);
    }
}