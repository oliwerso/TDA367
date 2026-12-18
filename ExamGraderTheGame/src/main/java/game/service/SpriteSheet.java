package game.service;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SpriteSheet {
    private Image image;
    private final Image original;
    private final int spriteWidth, spriteHeight;
    private Map<String, SpriteAnimation> animations = new HashMap<>();
    private final Map<Color, Image> outlined = new HashMap<>();

    public SpriteSheet(String fileName, int spriteWidth, int spriteHeight) {
        this.original = new Image(getClass().getResourceAsStream("/game/sprites/" + fileName));
        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
        this.image = scaleNearest(original, GameSettings.getScreenScale());
    }

    private ArrayList<Rectangle2D> chopUpFrames(int row) {
        int scale = GameSettings.getScreenScale();
        int frameW = spriteWidth * scale;
        int frameH = spriteHeight * scale;
        int count = (int) image.getWidth() / frameW;     // image is the SCALED sheet
        ArrayList<Rectangle2D> frames = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            frames.add(new Rectangle2D(i * frameW, row * frameH, frameW, frameH));
        }
        return frames;
    }

    public Image getOutlinedImage(Color color) {
        return outlined.computeIfAbsent(color, c ->
                scaleNearest(createOutline(original, c), GameSettings.getScreenScale()));
    }

    public Image getImage() {
        return image;
    }

    public Rectangle2D getRectangle2D() {
        return chopUpFrames(0).getFirst();
    }

    public SpriteAnimation getAnimation(String name) { return animations.get(name); }

    public SpriteSheet define(String name, int row) {
        SpriteAnimation animation = new SpriteAnimation(chopUpFrames(row), 0);
        animations.put(name, animation);
        return this;
    }

    public SpriteSheet define(String name, int row, double duration) {
        SpriteAnimation animation = new SpriteAnimation(chopUpFrames(row), duration);
        animations.put(name, animation);
        return this;
    }

    public static Image scaleNearest(Image img, int scaleFactor) {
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

    public static Image createOutline(Image img, Color color) {
        /*
        Create an outline for the specified image by checking every pixel
        and adding an "extra" pixel besides it, in chosen color.
         */
        int w = (int) img.getWidth();
        int h = (int) img.getHeight();
        PixelReader reader = img.getPixelReader();
        WritableImage out = new WritableImage(w, h);
        PixelWriter writer = out.getPixelWriter();

        int outlineArgb = toArgb(color);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                if (isOpaque(reader, x, y, w, h)) {
                    writer.setArgb(x, y, reader.getArgb(x, y));
                } else if (isOpaque(reader, x - 1, y, w, h)
                        || isOpaque(reader, x + 1, y, w, h)
                        || isOpaque(reader, x, y - 1, w, h)
                        || isOpaque(reader, x, y + 1, w, h)) {
                    writer.setArgb(x, y, outlineArgb);
                }
            }
        }
        return out;
    }

    private static boolean isOpaque(PixelReader r, int x, int y, int w, int h) {
        /*
        Checks if pixels are opaque
         */
        if (x < 0 || y < 0 || x >= w || y >= h) return false;
        return (r.getArgb(x, y) >>> 24) != 0; // ">>> 24" shifts it right to see if alpha channel is 0
    }

    private static int toArgb(Color c) {
        /*
        This method shifts each value and converts from a double to int
         */
        return ((int) Math.round(c.getOpacity() * 255) << 24)
                | ((int) Math.round(c.getRed()     * 255) << 16)
                | ((int) Math.round(c.getGreen()   * 255) << 8)
                |  (int) Math.round(c.getBlue()    * 255);
    }

    public static Image recolor(Image img, Color color) {
        int w = (int) img.getWidth(), h = (int) img.getHeight();
        PixelReader reader = img.getPixelReader();
        WritableImage out = new WritableImage(w, h);
        PixelWriter writer = out.getPixelWriter();
        int rgb = toArgb(color) & 0x00FFFFFF;
        for (int y = 0; y < h; y++)
            for (int x = 0; x < w; x++) {
                int alpha = reader.getArgb(x, y) >>> 24;
                if (alpha != 0) writer.setArgb(x, y, (alpha << 24) | rgb);
            }
        return out;
    }
    public Rectangle2D getFrame(int index) {
        ArrayList<Rectangle2D> frames = chopUpFrames(0);

        if (index < 0 || index >= frames.size()) {
            throw new IllegalArgumentException("Invalid frame index");
        }

        return frames.get(index);
    }
}
