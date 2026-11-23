package game.service;

public final class Clickable {
    public static void enable(Sprite sprite, Runnable action) {
        sprite.setOnMousePressed(e -> action.run());
    }

    public static void disable(Sprite sprite) {
        sprite.setOnMousePressed(null);
    }
}
