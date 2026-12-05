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

    public static void moveWith(BaseSprite handle, BaseSprite... followers){
        moveWith(handle, null, followers);
    }

    public static void moveWith(BaseSprite handle, Color color, BaseSprite... followers) {
        BaseSprite[] all = new BaseSprite[followers.length + 1];
        all[0] = handle;
        System.arraycopy(followers, 0, all, 1, followers.length);

        Highlight.enableHighlight(handle, color);

        double[] mouse = new double[2];
        double[][] start = new double[all.length][2];

        handle.setOnMousePressed(e -> {
            mouse[0] = e.getSceneX();
            mouse[1] = e.getSceneY();
            for (int i = 0; i < all.length; i++) {
                start[i][0] = all[i].getLayoutX();
                start[i][1] = all[i].getLayoutY();
                all[i].toFront();
            }
        });

        handle.setOnMouseDragged(e -> {
            double dx = e.getSceneX() - mouse[0];
            double dy = e.getSceneY() - mouse[1];
            for (int i = 0; i < all.length; i++) {
                all[i].setLayoutX(Math.round(start[i][0] + dx));
                all[i].setLayoutY(Math.round(start[i][1] + dy));
            }
        });
    }
}