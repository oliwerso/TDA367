package game.view;

import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.application.Platform;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.ScrollPane;

import java.util.ArrayList;
import java.util.List;

public class LevelView extends Pane {
    private List<Sprite> levelCirkelSprites;
    private ScrollPane scrollPane;
    private Sprite returnHomeButton;
    private Pane levelContent;
    private LevelSelectView levelSelectView;

    public LevelView() {
        levelContent = new Pane();
        scrollPane = new ScrollPane(levelContent);
        levelCirkelSprites = new ArrayList<>();

        createLevelContent();

        int screenWidth = GameSettings.getBaseWidth()  * GameSettings.getScreenScale();
        int screenHeight = GameSettings.getBaseHeight() * GameSettings.getScreenScale();
        scrollPane.setPrefSize(screenWidth, screenHeight);
        scrollPane.setMinSize(screenWidth, screenHeight);
        scrollPane.setMaxSize(screenWidth, screenHeight);

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        enableHorizontalScrolling();

        getChildren().add(scrollPane);
        createReturnHomeButton();

        levelSelectView = new LevelSelectView();
        getChildren().add(levelSelectView);
    }

    private void createLevelContent(){

        SpriteSheet scrollBackgroundSheet = new SpriteSheet("levelBackgroundScroll.png", 1024, 350);
        Sprite scrollBackground = new Sprite(scrollBackgroundSheet);
        scrollBackground.setPosition(0, -GameSettings.getScreenHeightOffset());

        SpriteSheet levelCircleSheet = new SpriteSheet("levelCircle.png",56,56);
        for(int i = 0; i<9; i++){
            Sprite circle = new Sprite(levelCircleSheet);
            levelCirkelSprites.add(circle);
        }
        // sätter position för Level cirklar
        levelCirkelSprites.get(0).setPosition(42,208- GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(1).setPosition(146,81-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(2).setPosition(290,184-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(3).setPosition(391,109-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(4).setPosition(505,232-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(5).setPosition(578,72-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(6).setPosition(702,154-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(7).setPosition(828,70-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(8).setPosition(933,190-GameSettings.getScreenHeightOffset());

        levelContent.getChildren().add(scrollBackground);

        for(int i = 0; i<9; i++){
            levelContent.getChildren().add(levelCirkelSprites.get(i));
        }
    }
    private void createReturnHomeButton(){
        SpriteSheet sheet = new SpriteSheet("levelReturnHomeButton.png",30,30);
        returnHomeButton = new Sprite(sheet);
        returnHomeButton.setPosition(6,6);
        getChildren().add(returnHomeButton);
    }
    public List<Sprite> getLevelCirkelSprites(){
        return levelCirkelSprites;
    }
    public Sprite getLevelCircle(int index){
        return levelCirkelSprites.get(index);
    }
    public Sprite getReturnHomeButton(){return returnHomeButton;}

    public LevelSelectView getLevelSelectView() { return levelSelectView; }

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

    public ScrollPane getScrollPane() {
        return scrollPane;
    }
}
