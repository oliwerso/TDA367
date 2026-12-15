package game.service;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Sprite extends BaseSprite {
    protected final SpriteSheet spriteSheet;

    public Sprite(SpriteSheet spriteSheet) {
        super(spriteSheet.getImage());
        this.spriteSheet = spriteSheet;
        setViewport(spriteSheet.getRectangle2D());
    }

    @Override
    public void setOutline(Color color) {
        setImage(color == null ? spriteSheet.getImage() : spriteSheet.getOutlinedImage(color));
    }

    @Override
    public void setPosition(double x, double y){
        setLayoutX(x * GameSettings.getScreenScale());
        setLayoutY(y * GameSettings.getScreenScale());
    }
    public void setFrame(int index) {
        setViewport(spriteSheet.getFrame(index));
    }
}
