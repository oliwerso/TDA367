package game.service;

public final class Draggable {
    public static void enable(Sprite sprite) {
        double[] offset = new double[2];

        sprite.setOnMousePressed(e -> {
            offset[0] = e.getSceneX() - sprite.getLayoutX();
            offset[1] = e.getSceneY() - sprite.getLayoutY();
        });

        sprite.setOnMouseDragged(e -> {
            sprite.setLayoutX(Math.round(e.getSceneX() - offset[0]));
            sprite.setLayoutY(Math.round(e.getSceneY() - offset[1]));
        });
    }

    public static void disable(Sprite sprite) {
        sprite.setOnMousePressed(null);
        sprite.setOnMouseDragged(null);
    }
}