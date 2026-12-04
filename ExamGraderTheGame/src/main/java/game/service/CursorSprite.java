package game.service;

import javafx.scene.ImageCursor;

public class CursorSprite {
    private final static int WIDTH = 32;
    private final static int HEIGHT = 32;
    private static final ImageCursor DEFAULT;
    private static final ImageCursor HAND;


    static {
        DEFAULT = new ImageCursor(
                new SpriteSheet("CursorDefault.png", WIDTH, HEIGHT).getImage()
        );

        HAND = new ImageCursor(
                new SpriteSheet("CursorHand.png", WIDTH, HEIGHT).getImage()
        );
    }

    private CursorSprite() {}

    public static ImageCursor getDEFAULT(){
        return DEFAULT;
    }

    public static ImageCursor getHAND(){
        return HAND;
    }
}
