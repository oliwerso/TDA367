package game.service;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class AnimatedSprite extends Sprite {
    private String currentAnimation;
    private int currentFrame = 0;
    private Timeline timeline;

    public AnimatedSprite(SpriteSheet spriteSheet, String startAnimation) {
        super(spriteSheet);
        setCurrentAnimation(startAnimation);
        setViewport(spriteSheet.getAnimation(currentAnimation).getFrame(0));
    }

    public void setFrame(int i){
        currentFrame = i;
        setViewport(spriteSheet.getAnimation(currentAnimation).getFrame(i));
    }

    public void setCurrentAnimation(String name) {
        stop();
        this.currentAnimation = name;
        this.currentFrame = 0;
        setViewport(spriteSheet.getAnimation(name).getFrame(0));
    }
    public void loop() {
        play(Animation.INDEFINITE);
    }

    public void stop() {
        if (timeline != null) timeline.stop();
    }

    public void play(int cycles) {
        play(cycles, null);
    }

    public void play(int cycles, Runnable onFinished) {
        stop();

        SpriteAnimation ani = spriteSheet.getAnimation(currentAnimation);
        if (ani.isStatic()) return;

        timeline = new Timeline(new KeyFrame(Duration.millis(ani.getDuration()),
                e -> setFrame((currentFrame + 1) % ani.getFrameCount())
        ));
        timeline.setCycleCount(cycles == Animation.INDEFINITE
                ? cycles
                : ani.getFrameCount() * cycles);

        timeline.setOnFinished(e -> {setFrame(0);

            if (onFinished != null) {
                onFinished.run();
            }
        });

        timeline.play();
    }

}
