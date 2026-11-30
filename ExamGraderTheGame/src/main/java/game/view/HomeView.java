package game.view;

import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

public class HomeView extends Pane {
    private Sprite backgroundSprite;
    private Sprite playButtonSprite;
    private Sprite shopButtonSprite;
    private Sprite settingsButtonSprite;

    public HomeView(){
        createBackground();
        createSettingButton();
        createPlayButton();
        createShopButton();

    }

    public void createPlayButton(){
        SpriteSheet startButtonSpriteSheet = new SpriteSheet("playButton.png",88,88);
        startButtonSpriteSheet.define("default",0,0);
        playButtonSprite = new Sprite(startButtonSpriteSheet,"default");

        playButtonSprite.setPosition(196,160);

        getChildren().add(playButtonSprite);
    }
    public void createSettingButton(){
        SpriteSheet settingSheet = new SpriteSheet("HomeSettingButton.png",60,60);

        settingSheet.define("defualt",0,0);

        settingsButtonSprite = new Sprite(settingSheet,"defualt");
        settingsButtonSprite.setPosition(120,170);

        getChildren().add(settingsButtonSprite);
    }
    public void createShopButton(){
        SpriteSheet shopSheet = new SpriteSheet("HomeShopButton.png",60,60);
        shopSheet.define("default",0,0);
        shopButtonSprite = new Sprite(shopSheet,"default");
        shopButtonSprite.setPosition(300,170);
        getChildren().add(shopButtonSprite);
    }

    public void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("homebackground.png",480,270);
        backgroundSheet.define("default",0,0);

        backgroundSprite = new Sprite(backgroundSheet,"default");

        backgroundSprite.setPosition(0,0);

        getChildren().add(backgroundSprite);
    }

    public Sprite getPlayButton(){return playButtonSprite;}

    public Sprite getShopButton() {return shopButtonSprite;}

    public Sprite getSettings() {return settingsButtonSprite;}

}
