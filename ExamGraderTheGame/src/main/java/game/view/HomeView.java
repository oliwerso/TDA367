package game.view;

import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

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
        SpriteSheet startButtonSpriteSheet = new SpriteSheet("stratknapp.png",100,100);
        playButtonSprite = new Sprite(startButtonSpriteSheet);

        playButtonSprite.setPosition(190,160);

        getChildren().add(playButtonSprite);
    }
    public void createSettingButton(){
        SpriteSheet settingSheet = new SpriteSheet("HomeSettingButton.png",60,60);

        settingsButtonSprite = new Sprite(settingSheet);
        settingsButtonSprite.setPosition(120,170);

        getChildren().add(settingsButtonSprite);
    }
    public void createShopButton(){
        SpriteSheet shopSheet = new SpriteSheet("HomeShopButton.png",60,60);
        shopButtonSprite = new Sprite(shopSheet);
        shopButtonSprite.setPosition(300,170);

        getChildren().add(shopButtonSprite);

    }

    public void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("homebackground.png",480,270);

        backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,0);

        getChildren().add(backgroundSprite);
    }

    public Sprite getPlayButton(){return playButtonSprite;}

    public Sprite getShopButton() {return shopButtonSprite;}

    public Sprite getSettings() {return settingsButtonSprite;}

}
