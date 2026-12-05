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
        int h = font.getLetterHeight();

        String[] lines = text.split("\n", -1);

        int widest = 0;
        for (String line : lines) {
            int lineWidth = 0;
            for (char c : line.toCharArray()) lineWidth += font.getCharacterWidth(c);
            widest = Math.max(widest, lineWidth);
        }

        WritableImage img = new WritableImage(
                Math.max(1, widest) + PAD * 2,
                Math.max(1, lines.length * h) + PAD * 2);
        PixelWriter writer = img.getPixelWriter();
        PixelReader reader = font.getImage().getPixelReader();

        for (int row = 0; row < lines.length; row++) {
            int x = PAD;
            for (char c : lines[row].toCharArray()) {
                Rectangle2D r = font.getCharacter(c);
                if (r != null) {
                    writer.setPixels(x, PAD + row * h,
                            (int) r.getWidth(), (int) r.getHeight(),
                            reader, (int) r.getMinX(), (int) r.getMinY());
                }
                x += font.getCharacterWidth(c);
            }
        }

        Image result = img;
        if (fill != null)    result = SpriteSheet.recolor(result, fill);
        if (outline != null) result = SpriteSheet.createOutline(result, outline);
        setImage(SpriteSheet.scaleNearest(result, GameSettings.getScreenScale()));
    }

    public void setPosition(double x, double y) {
        setLayoutX(x * GameSettings.getScreenScale());
        setLayoutY(y * GameSettings.getScreenScale());
    }
}