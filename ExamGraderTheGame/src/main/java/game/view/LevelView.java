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

        levelSelectView = new LevelSelectView();
        getChildren().add(levelSelectView);
    }

    private void createLevelContent(){

        SpriteSheet scrollBackgroundSheet = new SpriteSheet("levelBackgroundScroll.png", 1024, 350);
        Sprite scrollBackground = new Sprite(scrollBackgroundSheet);
        scrollBackground.setPosition(0, -GameSettings.getScreenHeightOffset());

        SpriteSheet levelCircleSheet = new SpriteSheet("levelCircle.png",54,54);
        for(int i = 0; i<9; i++){
            Sprite circle = new Sprite(levelCircleSheet);
            levelCirkelSprites.add(circle);
        }
        // sätter position för Level cirklar
        levelCirkelSprites.get(0).setPosition(43,209- GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(1).setPosition(147,82-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(2).setPosition(291,185-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(3).setPosition(392,110-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(4).setPosition(506,233-GameSettings.getScreenHeightOffset());
        levelCirkelSprites.get(5).setPosition(579,73-GameSettings.getScreenHeightOffset());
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
