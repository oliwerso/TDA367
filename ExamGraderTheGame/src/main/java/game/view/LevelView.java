package game.view;

import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.application.Platform;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.ScrollPane;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class LevelView extends Pane {
    private List<Sprite> levelCirkelSprites;
    private ScrollPane scrollPane;
    private Pane levelContent;


    public LevelView() {
        levelContent = new Pane();
        scrollPane = new ScrollPane(levelContent);
        levelCirkelSprites = new ArrayList<>();

        createLevelContent();


        scrollPane.setPrefSize(
                GameSettings.getScreenWidth(),
                GameSettings.getScreenHeight()
        );

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        enableHorizontalScrolling();

        getChildren().add(scrollPane);

        creatArrows();

    }

    private void createLevelContent(){

        SpriteSheet scrollBackgroundSheet = new SpriteSheet("levelBackgroundScroll.png",1024,350);
        scrollBackgroundSheet.define("default",0,0);

        Sprite scrollBackground = new Sprite(scrollBackgroundSheet,"default");

        scrollBackground.setPosition(0,-GameSettings.getScreenHeightOffset());


        SpriteSheet levelCircleSheet = new SpriteSheet("levelCircle.png",54,54);
        levelCircleSheet.define("default",0,0);

        for(int i = 0; i<9; i++){
            Sprite circle = new Sprite(levelCircleSheet,"default");
            levelCirkelSprites.add(circle);
        }
        // sätter position för Level cirklar
        levelCirkelSprites.get(0).setPosition(43,209- GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(1).setPosition(147,82-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(2).setPosition(291,185-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(3).setPosition(392,110-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(4).setPosition(506,233-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(5).setPosition(580,49-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(6).setPosition(703,155-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(7).setPosition(829,71-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(8).setPosition(934,191-GameSettings.getScreenHeightOffset());

        levelContent.getChildren().add(scrollBackground);

        for(int i = 0; i<9; i++){
            levelContent.getChildren().add(levelCirkelSprites.get(i));
        }
    }
    public List<Sprite> getLevelCirkelSprites(){
        return levelCirkelSprites;
    }
    public Sprite getLevelCircle(int index){
        return levelCirkelSprites.get(index);
    }

    private void enableHorizontalScrolling() {

        scrollPane.addEventFilter(ScrollEvent.SCROLL, event -> {

            double delta = event.getDeltaX();

            // Om användaren scrollar vertikalt,
            // använd den rörelsen för horisontell scrollning.
            if (delta == 0) {
                delta = event.getDeltaY();
            }

            double contentWidth = levelContent.getBoundsInLocal().getWidth();

            double viewportWidth = scrollPane.getViewportBounds().getWidth();

            double scrollRange = contentWidth - viewportWidth;

            if (scrollRange <= 0) return;

            double newValue = scrollPane.getHvalue() - delta / scrollRange;

            scrollPane.setHvalue(Math.max(0, Math.min(1, newValue)));

            event.consume();
        });
    }
    private  Timeline holdScroll;

    private void creatArrows() {
       SpriteSheet arrowSheet = new SpriteSheet("arrow.jpg", 612 , 612);

       arrowSheet.define("default", 0, 100);

       
        Sprite leftArrow = new Sprite(arrowSheet, "default");
        Sprite rightArrow = new Sprite(arrowSheet, "default");

        int scale = GameSettings.getScreenScale();

        // Storlek
        leftArrow.setFitWidth(40 * scale);
        leftArrow.setFitHeight(40 * scale);

        rightArrow.setFitWidth(40 * scale);
        rightArrow.setFitHeight(40 * scale);

        // Rotation
        leftArrow.setRotate(90);
        rightArrow.setRotate(-90);
        
        // Position
        leftArrow.setPosition(10, 115);
        rightArrow.setPosition(430, 115);

        // Scrolling
        leftArrow.setOnMousePressed( event -> {
            startScrolling(-1);

        } );
        leftArrow.setOnMouseReleased( event -> {
            stopScrolling();

        } );
        rightArrow.setOnMousePressed( event -> {
            startScrolling(1);

        } );
        rightArrow.setOnMouseReleased( event -> {
            stopScrolling();

        } );        
        getChildren().addAll(leftArrow, rightArrow);
    }

    private   void scrollPixels(double pixels) {

        double scrollWith = 
            levelContent.getLayoutBounds().getWidth() 
                -  scrollPane.getViewportBounds().getWidth();
        
        if (scrollWith <= 0 ) {
        return ;
        } 

        double newValue = 
            scrollPane.getHvalue() + pixels / scrollWith;
        

        scrollPane.setHvalue(
                Math.max(0, Math.min(1, newValue))
        );

        //scrollPixels(1); // Scrolla Vänster
        //scrollPixels(-1); // Scrolla Höger
        //scrollPixels(3); // Scroll 3x år vänster
     }

    

    // Funktion som styr hålla inne
    private void startScrolling(double direction) {

        stopScrolling();

        // Flytta en pixle direkt
        scrollPixels(direction);

        // Fortästta flytta när knappen hålls in
        holdScroll = new Timeline( new KeyFrame(Duration.millis(16), event -> {
            scrollPixels(direction * 3);
        }));

        holdScroll.setDelay(Duration.millis(200));
        holdScroll.setCycleCount(Timeline.INDEFINITE);
        holdScroll.play();
    }  

    private void stopScrolling() {
        
        if (holdScroll != null) {
            holdScroll.stop();
        }
    } 
}
    
    

