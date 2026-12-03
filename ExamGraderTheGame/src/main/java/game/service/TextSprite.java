package game.service;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.*;
import javafx.scene.paint.Color;

public class TextSprite extends BaseSprite{
    private static final int PAD = 1;
    private final Font font;
    private String text = "";
    private Color fill;
    private Color outline;

    public TextSprite(Font font, String text) {
        super(font.getImage());
        this.font = font;
        setText(text);
    }

    public void setText(String text)  { this.text = text;    render(); }
    public void setFill(Color c)      { this.fill = c;       render(); }
    public void setOutline(Color c)   { this.outline = c;    render(); }

    private void render() {
        int w = font.getLetterWidth();
        int h = font.getLetterHeight();

        String[] lines = text.split("\n", -1);
        int widest = 0;
        for (String line : lines) widest = Math.max(widest, line.length()); // Gets the widest part of the text

        WritableImage img = new WritableImage(
                Math.max(1, widest * w) + PAD * 2,
                Math.max(1, lines.length * h) + PAD * 2);
        PixelWriter writer = img.getPixelWriter();
        PixelReader reader = font.getImage().getPixelReader();

        for (int row = 0; row < lines.length; row++) {
            for (int col = 0; col < lines[row].length(); col++) {
                Rectangle2D r = font.getCharacter(lines[row].charAt(col));
                if (r == null) continue;
                writer.setPixels(PAD + col * w, PAD + row * h,
                        (int) r.getWidth(), (int) r.getHeight(),
                        reader, (int) r.getMinX(), (int) r.getMinY());
            }
        }

        Image result = img;
        // If properties are set
        if (fill != null)    result = SpriteSheet.recolor(result, fill);
        if (outline != null) result = SpriteSheet.createOutline(result, outline);
        setImage(SpriteSheet.scaleNearest(result, GameSettings.getScreenScale()));
    }

    public void setPosition(double x, double y) {
        setLayoutX(x * GameSettings.getScreenScale());
        setLayoutY(y * GameSettings.getScreenScale());
    }
}