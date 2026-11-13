package game.service;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

import java.util.ArrayList;

public class SpriteSheet {
    private Image image;
    private final int spriteWidth, spriteHeight;
    private ArrayList<Rectangle2D> frames = new ArrayList<>();
    
    public SpriteSheet(String fileName, int spriteWidth, int spriteHeight){
        image = new Image(getClass().getResourceAsStream("/game/sprites/" + fileName));
        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
        image = scaleNearest(image, GameSettings.getScreenScale());
        chopUpFrames();
    }

    private void chopUpFrames() {
        int scale = GameSettings.getScreenScale();
        int count = (int) image.getWidth() / spriteWidth;
        for (int i = 0; i < count; i++) {
            frames.add(new Rectangle2D(i * spriteWidth * scale, 0, spriteWidth * scale, spriteHeight * scale));
        }
    }

    public Image getImage() {
        return image;
    }

    public ArrayList<Rectangle2D> getFrames() { return  frames; }

    public int getFrameCount(){ return getFrames().size(); }

    public Rectangle2D getFrame(int i) {
        if (i > frames.size())
            throw new IndexOutOfBoundsException();
        return frames.get(i);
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
