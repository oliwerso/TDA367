package game.view;

import game.service.GameSettings;
import game.service.Media;
import game.service.Sprite;
import game.service.SpriteSheet;
import game.service.*;
import javafx.scene.layout.Pane;

public class GameView extends Pane {
    private ExamView examView;
    private CheckListView checkListView;
    private MenuView menuView;
    private Sprite examSprite;
    private Sprite checkListSprite;
    private Sprite toggleLightSprite;
    private Sprite lampLightSprite;
    private Sprite lampSprite;
    private Sprite computerSprite;
    private Sprite passStampSprite;
    private Sprite failStampSprite;
    private Sprite penSprite;
    private Sprite menuButton;
    private boolean lightOn = true;

    public GameView(ExamView examView, MenuView menuView,CheckListView checkListView){
        this.examView = examView;
        this.menuView = menuView;
        this.checkListView = checkListView;
        createBackground();
        createRainWindow();
        createPenHolder();
        createExamSprite();
        createCheckListSprite();
        createPassAndFailStamps();
        crateComputerSprite();
        createLampSprits();

        this.checkListView.setVisible(false);
        this.examView.setVisible(false);
        getChildren().add(this.checkListView);
        getChildren().add(this.examView);

        setPickOnBounds(false);
        createPenSprite();
        createMenuButton();
    }

    private void createBackground(){
        SpriteSheet backgrundSheet = new SpriteSheet("gameBackground(2).png",480,350);
        Sprite backgroundSprite = new Sprite(backgrundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createMenuButton() {
        SpriteSheet sheet = new SpriteSheet("buttonMeny.png", 28, 28);
        menuButton = new Sprite(sheet);
        menuButton.setPosition(440, 10);
        getChildren().add(menuButton);
    }

    private void createRainWindow(){
        Media.play("rain.mp3");
        Media.setVolume("rain.mp3", 0.1);
        SpriteSheet sheet = new SpriteSheet("gameRainWindow.png",170,120);
        sheet.define("rain",0,150);
        AnimatedSprite window = new AnimatedSprite(sheet,"rain");
        window.setPosition(20,10-GameSettings.getScreenHeightOffset());
        window.loop();
        getChildren().add(window);

    }
    private void createPenHolder(){
        SpriteSheet sheet = new SpriteSheet("GamePenHolder.png",45,70);
        Sprite penHolder = new Sprite(sheet);

        penHolder.setPosition(131,116-GameSettings.getScreenHeightOffset());
        getChildren().add(penHolder);

    }
    private void createPenSprite(){
        SpriteSheet sheet = new SpriteSheet("gamePen.png",55,55);
        penSprite = new Sprite(sheet);
        penSprite.setPosition(320,170);
        getChildren().add(penSprite);
    }
    private void createExamSprite(){
        SpriteSheet examSheet = new SpriteSheet("gameExamPaper.png",135,89);
        examSprite = new Sprite(examSheet);
        examSprite.setPosition(173,160);

        getChildren().add(examSprite);
    }
    private void createCheckListSprite(){
        SpriteSheet sheet = new SpriteSheet("gameChecklist.png",66,56);
        checkListSprite = new Sprite(sheet);
        checkListSprite.setPosition(120,170);
        getChildren().add(checkListSprite);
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

    public void showExamAndCheckList() {
        examView.setVisible(true);
        checkListView.setVisible(true);

        examView.toFront();
        checkListView.toFront();

    }
    public void closeExamAndCheckList() {
        checkListView.setVisible(false);
        examView.setVisible(false);
    }
    public void createMenuView(){getChildren().add(menuView);}
    public void closeMenuView(){getChildren().remove(menuView);}
    public void createComputerView(){
        // TODO skapa dator vyn
    }
    public void closeComputerView(){
        //TODO stäng dator vy
    }

    public ExamView getExamView(){return examView;}
    public MenuView getMenuView(){return menuView;}

    public CheckListView getCheckListView(){return checkListView;}

    public Sprite getExamSprite(){return examSprite;}

    public Sprite getToggleLightSprite(){return toggleLightSprite;}

    public Sprite getComputerSprite(){return computerSprite;}

    public Sprite getPassStampSprite(){return passStampSprite;}

    public Sprite getFailStampSprite(){return failStampSprite;}

    public Sprite getCheckListSprite(){return checkListSprite;}
    public Sprite getPenSprite(){return penSprite;}
    public Sprite getMenuButton() {
        return menuButton;
    }
}
