package game.view;

import game.service.Sprite;
import game.service.SpriteSheet;
import game.service.StaticImage;
import javafx.scene.layout.Pane;

public class HomeView extends Pane {

    private Sprite backgroundSprite;
    private Sprite playButtonSprite;
    private Sprite shopButtonSprite;
    private Sprite settingsButtonSprite;

    private StaticImage background;



    public HomeView(){
        createBackground();
        createSettingAndShopButton();
        createPlayButton();


    }

    public void createPlayButton(){

        SpriteSheet startButtonSpriteSheet = new SpriteSheet("playButton.png",88,88);
        startButtonSpriteSheet.define("default",0,200);
        playButtonSprite = new Sprite(startButtonSpriteSheet,"default");

        playButtonSprite.setPosition(196,160);

        getChildren().add(playButtonSprite);
    }
    public void createSettingAndShopButton(){
        SpriteSheet shopSheet = new SpriteSheet("HomeShopButton.png",60,60);
        SpriteSheet settingSheet = new SpriteSheet("HomeSettingButton.png",60,60);

        shopSheet.define("default",0,200);
        settingSheet.define("defualt",0,200);

        shopButtonSprite = new Sprite(shopSheet,"default");
        settingsButtonSprite = new Sprite(settingSheet,"defualt");

        shopButtonSprite.setPosition(300,170);
        settingsButtonSprite.setPosition(120,170);


        getChildren().add(shopButtonSprite);
        getChildren().add(settingsButtonSprite);


    }

    public void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("homebackground.png",480,270);
        backgroundSheet.define("default",0,200);

        backgroundSprite = new Sprite(backgroundSheet,"default");

        backgroundSprite.setPosition(0,0);

        getChildren().add(backgroundSprite);
    }

    public Sprite getPlayButton(){return playButtonSprite;}

    public Sprite getShopButton() {return shopButtonSprite;}

    public Sprite getSettings() {return settingsButtonSprite;}

}
