package game.service;

import javafx.geometry.Rectangle2D;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.scene.text.FontSmoothingType;
import javafx.scene.text.Text;

import java.util.HashMap;
import java.util.Map;

public final class Font {
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!?#%&/():=.,*+-'";
    private final Image original;
    private final int letterWidth, letterHeight;
    private final Map<Character, Rectangle2D> letters = new HashMap<>();

    private Font(Image original, int letterWidth, int letterHeight) {
        this.original = original;
        this.letterWidth = letterWidth;
        this.letterHeight = letterHeight;

        int columns = (int) original.getWidth() / letterWidth;
        for (int i = 0; i < CHARACTERS.length(); i++) {
            letters.put(CHARACTERS.charAt(i), new Rectangle2D(
                    (i % columns) * letterWidth, (int)(i / columns) * letterHeight,
                    letterWidth, letterHeight));
        }
    }

    /*
    This is a work in progress
    public static Font fromImage(String fileName, int letterWidth, int letterHeight) {
        Image img = new Image(Font.class.getResourceAsStream("/game/sprites/" + fileName));
        return new Font(img, letterWidth, letterHeight);
    }
    */

    /** From a TTF, rendered at its native pixel size. */
    public static Font fromTtf(String resource, double size, int letterWidth, int letterHeight) {
        javafx.scene.text.Font ttf = javafx.scene.text.Font.loadFont(
                Font.class.getResourceAsStream("/game/fonts/" + resource), size);
        if (ttf == null) throw new IllegalStateException("Could not load font " + resource);
        return new Font(renderSheet(ttf, letterWidth, letterHeight), letterWidth, letterHeight);
    }

    private static Image renderSheet(javafx.scene.text.Font ttf, int cw, int ch) {
        WritableImage sheet = new WritableImage(CHARACTERS.length() * cw, ch);
        PixelWriter writer = sheet.getPixelWriter();

        // This is to create transparent background
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);

        for (int i = 0; i < CHARACTERS.length(); i++) {
            Text t = new Text(String.valueOf(CHARACTERS.charAt(i)));
            t.setFont(ttf);
            t.setFill(Color.WHITE);
            t.setFontSmoothingType(FontSmoothingType.GRAY);
            t.setTextOrigin(VPos.TOP);

            WritableImage cell = new WritableImage(cw, ch);
            new Group(t).snapshot(params, cell); // Creates a valid javafx image

            PixelReader reader = cell.getPixelReader();
            for (int y = 0; y < ch; y++) {
                for (int x = 0; x < cw; x++) {
                    boolean on = (reader.getArgb(x, y) >>> 24) > 127; // checks if transparent
                    writer.setArgb(i * cw + x, y,
                            on ? 0xFFFFFFFF : 0);
                }
            }
        }
        return sheet;
    }

    public Image getImage() { return original; }
    public Rectangle2D getCharacter(char c) { return letters.get(c); }
    public int getLetterWidth() { return letterWidth; }
    public int getLetterHeight() { return letterHeight; }
}