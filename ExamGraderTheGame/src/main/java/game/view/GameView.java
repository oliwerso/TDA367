package game.view;

import game.model.StampType;
import game.service.*;
import javafx.animation.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class GameView extends Pane {
    private ExamView examView;
    private CheckListView checkListView;
    private MenuView menuView;
    private LevelInfoView levelInfoView;
    private Sprite examSprite;
    private Sprite checkListSprite;
    private Sprite toggleLightSprite;
    private Sprite lampLightSprite;
    private Sprite lampSprite;
    private ComputerView computerView;
    private Sprite computerSprite;
    private Sprite keyboardSprite;
    private Sprite clockSprite;
    private AnimatedSprite passStampSprite;
    private AnimatedSprite failStampSprite;
    private Sprite stampMarkFail;
    private Sprite stampMarkPass;
    private Sprite penSprite;
    private Sprite menuButton;
    private Sprite penHolderSprite;
    private Sprite submitExamButton;
    private Sprite examPapersSprite;
    private boolean lightOn = true;
    private static final int STACK_FRAME_COUNT = 11;
    private static final Font FONT_BOLD = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf",8,8,8);

    public GameView(ExamView examView, MenuView menuView,CheckListView checkListView, ComputerView computerView){
        this.examView = examView;
        this.menuView = menuView;
        this.checkListView = checkListView;
        this.computerView = computerView;
        createBackground();
        createRainWindow();
        createPenHolder();
        createExamSprite();
        createPassAndFailMarks();
        createCheckListSprite();
        createPassAndFailStamps();
        crateComputerSprite();
        createKeyBoardSprite();
        createClockSprite();
        createLampSprits();
        createExamPaperStack();

        this.checkListView.setVisible(false);
        this.examView.setVisible(false);
        getChildren().add(this.checkListView);
        getChildren().add(this.examView);

        setPickOnBounds(false);

        createMenuButton();
        createSubmitExamButton();
        createPenSprite();

        levelInfoView = new LevelInfoView();
        getChildren().add(levelInfoView);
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
    public void createSubmitExamButton(){
        SpriteSheet sheet = new SpriteSheet("gameSubmitExam.png",70,35);
        submitExamButton = new Sprite(sheet);
        submitExamButton.setPosition(20,230);
        getChildren().add(submitExamButton);
    }
    public void createExamPaperStack(){
        SpriteSheet sheet = new SpriteSheet("gameExamPapersSheet.png",101,130);
        examPapersSprite = new Sprite(sheet);
        examPapersSprite.setPosition(385,100);
        getChildren().add(examPapersSprite);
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
        penHolderSprite = new Sprite(sheet);

        penHolderSprite.setPosition(131,116-GameSettings.getScreenHeightOffset());
        getChildren().add(penHolderSprite);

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
        checkListSprite.setPosition(115,195);
        getChildren().add(checkListSprite);
    }
    private void crateComputerSprite(){
        SpriteSheet computerSheet = new SpriteSheet("gameComputer1.png",114,120 );
        computerSprite = new Sprite(computerSheet);
        computerSprite.setPosition(10,100-GameSettings.getScreenHeightOffset());
        getChildren().add(computerSprite);
    }
    private void createKeyBoardSprite(){
        SpriteSheet sheet = new SpriteSheet("keyboard.png",140,72);
        keyboardSprite= new Sprite(sheet);
        keyboardSprite.setPosition(20,195-GameSettings.getScreenHeightOffset());
        getChildren().add(keyboardSprite);
    }
    private void createClockSprite(){
        SpriteSheet sheet = new SpriteSheet("clock.png",52,35);
        clockSprite= new Sprite(sheet);
        clockSprite.setPosition(310,160-GameSettings.getScreenHeightOffset());
        getChildren().add(clockSprite);
    }

    private void createPassAndFailStamps(){
        //Pass stamp
        SpriteSheet passStampSheet = new SpriteSheet("gamePassStamp1.png",70,50);
        passStampSheet.define("stamp",0,70);
        passStampSprite = new AnimatedSprite(passStampSheet,"stamp");
        passStampSprite.setPosition(195-12,150-GameSettings.getScreenHeightOffset()-9);
        // Fail stamp
        SpriteSheet failStampSheet = new SpriteSheet("gameFailStamp1.png",70,50);
        failStampSheet.define("stamp",0,50);
        failStampSprite = new AnimatedSprite(failStampSheet,"stamp");
        failStampSprite.setPosition(245-12,150-GameSettings.getScreenHeightOffset()-9);

        getChildren().addAll(passStampSprite,failStampSprite);
    }
    private void createPassAndFailMarks(){
        //Fail mark
        SpriteSheet sheetFail = new SpriteSheet("gameStampMarkFail.png",47,30);
        stampMarkFail = new Sprite(sheetFail);
        stampMarkFail.setPosition(245,200);
        stampMarkFail.setVisible(false);

        //Pass mark
        SpriteSheet sheetPass = new SpriteSheet("gameStampMarkPass.png",47,30);
        stampMarkPass = new Sprite(sheetPass);
        stampMarkPass.setPosition(195,200);
        stampMarkPass.setVisible(false);

        getChildren().addAll(stampMarkFail,stampMarkPass);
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
    public void showStampMark(StampType stampType){
        if(stampType.equals(StampType.FAILED)){
            stampMarkFail.setVisible(true);
        }else if(stampType.equals(StampType.PASSED)){
            stampMarkPass.setVisible(true);
        }
    }
    public void resetStampMarks() {
        stampMarkFail.setVisible(false);
        stampMarkPass.setVisible(false);
    }
    public void updateExamPaperStack(int remainingExams, int totalExams) {
        if (totalExams <= 0) {
            examPapersSprite.setFrame(STACK_FRAME_COUNT - 1);
            return;
        }

        double progress = (double) (totalExams - remainingExams) / totalExams;

        int frameIndex = (int) Math.round(progress * (STACK_FRAME_COUNT - 1));
        examPapersSprite.setFrame(frameIndex);
    }
    public void showStampAnimation(StampType stamptype) {
        AnimatedSprite stamp;
        if(stamptype.equals(StampType.PASSED)){
            stamp = passStampSprite;
        }else{
            stamp = failStampSprite;
        }

        double originalY = stamp.getTranslateY();
        // Lift
        TranslateTransition lift = new TranslateTransition(Duration.millis(200), stamp);
        lift.setByY(-50);
        lift.setInterpolator(Interpolator.EASE_OUT);
        // Move down and increase size
        TranslateTransition moveDown = new TranslateTransition(Duration.millis(300), stamp);
        moveDown.setByY(270);
        moveDown.setInterpolator(Interpolator.EASE_IN);

        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(300), stamp);
        scaleUp.setToX(1.4);
        scaleUp.setToY(1.4);
        scaleUp.setInterpolator(Interpolator.EASE_IN);

        ParallelTransition downAnimation = new ParallelTransition(moveDown, scaleUp);

        // Small bounce
        TranslateTransition bounce = new TranslateTransition(Duration.millis(100), stamp);
        bounce.setByY(-5);
        bounce.setInterpolator(Interpolator.EASE_OUT);

        // Return to original position
        TranslateTransition returnPosition = new TranslateTransition(Duration.millis(200), stamp);
        returnPosition.setToY(originalY);
        // Play sound when stamp hits paper
        Media.play("stamp.mp3");
        ScaleTransition returnScale = new ScaleTransition(Duration.millis(200), stamp);
        returnScale.setToX(1);
        returnScale.setToY(1);

        ParallelTransition returnAnimation = new ParallelTransition(returnPosition, returnScale);
        // Play the stamp animation when it hits the paper
        downAnimation.setOnFinished(e -> {
            // shake objects when hit papper
            Shakeable.shake(penSprite, computerSprite, penHolderSprite,lampLightSprite,lampSprite,examSprite,checkListSprite,clockSprite,keyboardSprite);
            // show stamp mark
            showStampMark(stamptype);
            stamp.play(1, () -> {
                returnAnimation.play();
            });
        });
        // Play the complete animation
        SequentialTransition fullAnimation = new SequentialTransition(lift, downAnimation, bounce);
        fullAnimation.play();
    }
    public void animateExamOut(Runnable onFinished) {
        // Move exam down
        TranslateTransition slideDown = new TranslateTransition(Duration.millis(450), examSprite);

        slideDown.setByY(GameSettings.getScreenHeight() + examSprite.getBoundsInLocal().getHeight());

        slideDown.setInterpolator(Interpolator.EASE_IN);

        slideDown.setOnFinished(event -> {
            examSprite.setVisible(false);
            if (onFinished != null) {
                onFinished.run();
            }});

        slideDown.play();
        resetStampMarks();
    }

    public void showErrorMessage(String errorMessage){
        TextSprite errorText = new TextSprite(FONT_BOLD, errorMessage);
        errorText.setPosition(100, 250);
        errorText.setFill(Color.RED);
        errorText.setOutline(Color.WHITE);
        getChildren().add(errorText);

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> getChildren().remove(errorText));

        pause.play();
    }

    public void resetExamSprite() {
        examSprite.setTranslateY(0);
        examSprite.setVisible(true);
    }

    public void showExamAndCheckList() {
        Media.play("freesound_community-paper-98966.mp3");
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
        Media.play("universfield-computer-mouse-click-352734.mp3");
        getChildren().add(computerView);
    }
    public void closeComputerView(){
        getChildren().remove(computerView);
    }

    public ExamView getExamView(){return examView;}
    public MenuView getMenuView(){return menuView;}

    public CheckListView getCheckListView(){return checkListView;}

    public ComputerView getComputerView() { return computerView; }

    public Sprite getExamSprite(){return examSprite;}

    public Sprite getToggleLightSprite(){return toggleLightSprite;}

    public Sprite getComputerSprite(){return computerSprite;}

    public AnimatedSprite getPassStampSprite(){return passStampSprite;}

    public AnimatedSprite getFailStampSprite(){return failStampSprite;}

    public Sprite getCheckListSprite(){return checkListSprite;}
    public Sprite getPenSprite(){return penSprite;}
    public Sprite getMenuButton() {
        return menuButton;
    }
    public Sprite getSubmitExamButton() {
        return submitExamButton;
    }

    public LevelInfoView getLevelInfoView(){ return levelInfoView; }
}
