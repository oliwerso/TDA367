package game.service;

import javafx.scene.Cursor;
import javafx.scene.paint.Color;

public final class Highlight {
    private Highlight(){}

    public static void enableHighlight(BaseSprite sprite, Color outline){
        sprite.setOnMouseEntered(e -> {
            sprite.setCursor(CursorSprite.getHAND());
            if(outline != null)
                sprite.setOutline(outline);
        });
        sprite.setOnMouseExited(e -> {
            sprite.setCursor(CursorSprite.getDEFAULT());
            if(outline != null)
                sprite.setOutline(null);
        });
    }

    public static void disableHighlight(BaseSprite sprite){
        sprite.setOnMouseEntered(null);
        sprite.setOnMouseExited(null);
        sprite.setOutline(null);
        sprite.setCursor(Cursor.DEFAULT);
    }
}