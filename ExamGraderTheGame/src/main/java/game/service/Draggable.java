package game.service;

import javafx.scene.paint.Color;

public final class Draggable{
    private Draggable(){}

    public static void enable(BaseSprite sprite) {
        enable(sprite, null);
    }

    public static void enable(BaseSprite sprite, Color color) {
        double[] offset = new double[2];

        sprite.setOnMousePressed(e -> {
            sprite.toFront();
            offset[0] = e.getSceneX() - sprite.getLayoutX();
            offset[1] = e.getSceneY() - sprite.getLayoutY();
        });

        sprite.setOnMouseDragged(e -> {
            sprite.setLayoutX(Math.round(e.getSceneX() - offset[0]));
            sprite.setLayoutY(Math.round(e.getSceneY() - offset[1]));
        });

        Highlight.enableHighlight(sprite, color);
    }

    public static void disable(BaseSprite sprite) {
        sprite.setOnMousePressed(null);
        sprite.setOnMouseDragged(null);
        Highlight.disableHighlight(sprite);
    }
}