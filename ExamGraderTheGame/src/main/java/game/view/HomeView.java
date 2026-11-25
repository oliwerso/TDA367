package game.view;

import game.service.Sprite;
import game.service.SpriteSheet;
import game.service.StaticImage;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class HomeView extends Pane {

    //private StaticImage playButton;
    private Sprite playButtonSprite;
    private Sprite levelButtonSprite;
    private Sprite settingsButtonSprite;

    private StaticImage background;



    public HomeView(){
        createBackground();
        createPlayButton();


    }

    public void createPlayButton(){

        SpriteSheet startButtonSpriteSheet = new SpriteSheet("playButton.png",88,88);
        startButtonSpriteSheet.define("default",0,200);
        playButtonSprite = new Sprite(startButtonSpriteSheet,"default");

        playButtonSprite.setPosition(196,130);


//        playButton = new StaticImage("/game/sprites/playButton.png");
//
//        playButton.setPosition(196,130);

        getChildren().add(playButtonSprite);
    }

    public void createBackground(){

        background = new StaticImage("/game/scene/homebackground.png");

       background.setPosition(0,0);

        getChildren().add(background);
    }

    public Sprite getPlayButton(){
        return playButtonSprite;
    }

    public Sprite getLevelButtonSprite() {
        return levelButtonSprite;
    }

    public Sprite getSettingsButtonSprite() {
        return settingsButtonSprite;
    }
    
    //    public void setPlayButtonGlow(boolean enabled) {
//        if (enabled) {
//            DropShadow glow = new DropShadow();
//            glow.setColor(Color.YELLOW);
//            glow.setRadius(20);
//            glow.setSpread(0.4);
//
//            playButton.setEffect(glow);
//        } else {
//            playButton.setEffect(null);
//        }
//    }
}
