package game.service;

public final class Clickable {
    public static void enable(Sprite sprite, Runnable action) {
        sprite.setOnMouseClicked(e -> action.run());
    }

    public static void disable(Sprite sprite) {
        sprite.setOnMouseClicked(null);
    }
}
