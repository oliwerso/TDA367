package game.view;

import game.service.StaticImage;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class HomeView extends Pane {

    private StaticImage playButton;

    private StaticImage background;



    public HomeView(){
        createBackground();
        createPlayButton();


    }

    public void createPlayButton(){
        playButton = new StaticImage("/game/sprites/playButton.png");

        playButton.setPosition(196,130);

        getChildren().add(playButton);
    }

    public void createBackground(){

        background = new StaticImage("/game/scene/homebackground.png");

       background.setPosition(0,0);

        getChildren().add(background);
    }

    public ImageView getPlayButton(){
        return playButton;
    }
    public void setPlayButtonGlow(boolean enabled) {
        if (enabled) {
            DropShadow glow = new DropShadow();
            glow.setColor(Color.YELLOW);
            glow.setRadius(20);
            glow.setSpread(0.4);

            playButton.setEffect(glow);
        } else {
            playButton.setEffect(null);
        }
    }
}
