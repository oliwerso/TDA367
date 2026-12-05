package game.view;

import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

public class GameView extends Pane {
    private ExamView examView;
    private ComputerView computerView;
    private Sprite examSprite;
    private Sprite toggleLightSprite;
    private Sprite lampLightSprite;
    private Sprite lampSprite;
    private Sprite computerSprite;
    private Sprite passStampSprite;
    private Sprite failStampSprite;
    private boolean lightOn = true;

    public GameView(ExamView examView, ComputerView computerView){
        this.examView = examView;
        this.computerView = computerView;
        createBackground();
        createExamSprite();
        createPassAndFailStamps();
        crateComputerSprite();
        createLampSprits();
    }

    private void createBackground(){
        SpriteSheet backgrundSheet = new SpriteSheet("gameBackground.png",480,350);
        Sprite backgroundSprite = new Sprite(backgrundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }
    private void createExamSprite(){
        SpriteSheet examSheet = new SpriteSheet("gameExamPaper.png",135,89);
        examSprite = new Sprite(examSheet);

        examSprite.setPosition(173,160);

        getChildren().add(examSprite);

    }
    private void crateComputerSprite(){
        SpriteSheet computerSheet = new SpriteSheet("gameComputer1.png",114,120 );
        computerSprite = new Sprite(computerSheet);
        computerSprite.setPosition(10,100-GameSettings.getScreenHeightOffset());
        getChildren().add(computerSprite);
    }

    private void createPassAndFailStamps(){
        //Pass stamp
        SpriteSheet passStampSheet = new SpriteSheet("gamePassStamp.png",45,32);
        passStampSprite = new Sprite(passStampSheet);
        passStampSprite.setPosition(195,150-GameSettings.getScreenHeightOffset());
        // Fail stamp
        SpriteSheet failStampSheet = new SpriteSheet("gameFailStamp.png",45,32);
        failStampSprite = new Sprite(failStampSheet);
        failStampSprite.setPosition(245,150-GameSettings.getScreenHeightOffset());

        getChildren().addAll(passStampSprite,failStampSprite);
    }
    private void createLampSprits(){
        // lamp sprite
        SpriteSheet lampSheet = new SpriteSheet("gameLamp.png",81,119);
        lampSprite = new Sprite(lampSheet);
        lampSprite.setPosition(370,-GameSettings.getScreenHeightOffset());
        getChildren().add(lampSprite);
        // lamp light sprite
        SpriteSheet lampLightSheet = new SpriteSheet("gameLampLight.png",117,66);
        lampLightSprite = new Sprite(lampLightSheet);
        lampLightSprite.setPosition(352,110-GameSettings.getScreenHeightOffset());
        getChildren().add(lampLightSprite);
        // toggle light sprite
        SpriteSheet toggleLightSheet = new SpriteSheet("GameToggleLight.png",19,70);
        toggleLightSprite = new Sprite(toggleLightSheet);
        toggleLightSprite.setPosition(418,-GameSettings.getScreenHeightOffset());
        getChildren().add(toggleLightSprite);
    }

    public void toggleLight(){
        lightOn = !lightOn;
        lampLightSprite.setVisible(lightOn);
    }

    public void createExamView(){
        getChildren().add(examView);
    }
    public void closeExamView(){
        getChildren().remove(examView);
    }
    public void createComputerView(){
        getChildren().add(computerView);
    }
    public void closeComputerView(){
        getChildren().remove(computerView);
    }
    public ExamView getExamView(){return examView;}

    public ComputerView getComputerView(){return computerView;}

    public Sprite getExamSprite(){return examSprite;}

    public Sprite getToggleLightSprite(){return toggleLightSprite;}

    public Sprite getComputerSprite(){return computerSprite;}

    public Sprite getPassStampSprite(){return passStampSprite;}

    public Sprite getFailStampSprite(){return failStampSprite;}
}
