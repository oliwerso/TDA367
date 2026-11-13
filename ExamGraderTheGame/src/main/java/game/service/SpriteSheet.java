package game.service;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SpriteSheet {
    private Image image;
    private final int spriteWidth, spriteHeight;
    private Map<String, SpriteAnimation> animations = new HashMap<>();

    public SpriteSheet(String fileName, int spriteWidth, int spriteHeight){
        image = new Image(getClass().getResourceAsStream("/game/sprites/" + fileName));
        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
        image = scaleNearest(image, GameSettings.getScreenScale());
    }

    private ArrayList<Rectangle2D> chopUpFrames(int row) {
        int scale = GameSettings.getScreenScale();
        int count = (int) image.getWidth() / spriteWidth;
        ArrayList<Rectangle2D> frames = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            frames.add(new Rectangle2D(i * spriteWidth * scale, row * scale, spriteWidth * scale, row * scale + spriteHeight * scale));
        }
        return frames;
    }

    public Image getImage() {
        return image;
    }

    public SpriteAnimation getAnimation(String name) { return animations.get(name); }

    public SpriteSheet define(String name, int row, double duration) {
        SpriteAnimation animation = new SpriteAnimation(chopUpFrames(row), duration);
        animations.put(name, animation);
        return this;                       // lets you chain define() calls
    }

    private static Image scaleNearest(Image img, int scaleFactor) {
        int w = (int) img.getWidth();
        int h = (int) img.getHeight();
        WritableImage out = new WritableImage(w * scaleFactor, h * scaleFactor);
        PixelReader reader = img.getPixelReader();
        PixelWriter writer = out.getPixelWriter();
        for (int y = 0; y < h * scaleFactor; y++)
            for (int x = 0; x < w * scaleFactor; x++)
                writer.setArgb(x, y, reader.getArgb(x / scaleFactor, y / scaleFactor));
        return out;
    }
}
