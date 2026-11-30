package game.service;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Sprite extends ImageView {
    private final SpriteSheet spriteSheet;
    private int currentFrame = 0;
    private Timeline timeline;
    private String currentAnimation;

    public Sprite(SpriteSheet spriteSheet, String startAnimation) {
        super(spriteSheet.getImage());
        this.spriteSheet = spriteSheet;
        setCurrentAnimation(startAnimation);
        setViewport(spriteSheet.getAnimation(currentAnimation).getFrame(0));
    }

    public void setOutline(Color color) {
        setImage(color == null ? spriteSheet.getImage() : spriteSheet.getOutlinedImage(color));
    }

    public void setPosition(double x, double y){
        setLayoutX(x * GameSettings.getScreenScale());
        setLayoutY(y * GameSettings.getScreenScale());
    }

    public void setFrame(int i){
        currentFrame = i;
        setViewport(spriteSheet.getAnimation(currentAnimation).getFrame(i));
    }

    public void setCurrentAnimation(String currentAnimation) {
        this.currentAnimation = currentAnimation;
    }

    public void loop() {
        play(Animation.INDEFINITE);
    }

    public void stop() {
        if (timeline != null) timeline.stop();
    }

    public void play(int cycles) {
        stop();
        SpriteAnimation ani = spriteSheet.getAnimation(currentAnimation);
        timeline = new Timeline(new KeyFrame(Duration.millis(ani.getDuration()),
                e -> setFrame((currentFrame + 1) % ani.getFrameCount())));
        timeline.setCycleCount(cycles == Animation.INDEFINITE ? cycles : ani.getFrameCount() * cycles);
        timeline.play();
    }

}
