package game.service;

import javafx.scene.image.*;

public class StaticImage extends ImageView {


    public StaticImage(String file){
        Image img= new Image(getClass().getResource(file).toExternalForm());

        Image scaled = scaleNearest(img, GameSettings.getScreenScale());

        setImage(scaled);
    }
    public void setPosition(double x, double y) {
        setLayoutX(x * GameSettings.getScreenScale());
        setLayoutY(y * GameSettings.getScreenScale());
    }

    private Image scaleNearest(Image img, int scaleFactor) {
        int w = (int) img.getWidth();
        int h = (int) img.getHeight();

        WritableImage out = new WritableImage(
                w * scaleFactor, h * scaleFactor
        );

        PixelReader reader = img.getPixelReader();
        PixelWriter writer = out.getPixelWriter();

        for (int y = 0; y < h * scaleFactor; y++) {
            for (int x = 0; x < w * scaleFactor; x++) {
                writer.setArgb(x, y,
                        reader.getArgb(x / scaleFactor, y / scaleFactor));
            }
        }

        return out;
    }
}

