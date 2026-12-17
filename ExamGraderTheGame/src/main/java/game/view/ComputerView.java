package game.view;

import game.service.ScrollWindow;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ComputerView extends Pane {
    private Sprite backgroundSprite;
    private Sprite computer;
    private Sprite closeButton;
    private ScrollWindow window;
    private Sprite mouse;
    private Font font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf", 8, 8, 8);
    private Font fontBold = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf", 8, 8, 8);
    private final Map<String, TextSprite> codeSprites = new LinkedHashMap<>();
    private TextSprite searchText;
    private Sprite searchBar;

    public ComputerView(){
        createBackground();
        createComputer();
        createMouse();
    }

    private void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createComputer() {
        SpriteSheet computerSheet = new SpriteSheet("computerPage.png", 292, 232);
        computer = new Sprite(computerSheet);
        computer.setPosition(105, 60 - GameSettings.getScreenHeightOffset());

        SpriteSheet closeButtonSheet = new SpriteSheet("closeWindow.png", 10, 10);
        closeButton = new Sprite(closeButtonSheet);
        closeButton.setPosition(365, 34);


        SpriteSheet windowBackground = new SpriteSheet("computerBackground.png", 259, 193);
        window = new ScrollWindow(windowBackground, 0);
        window.setPosition(117, 85 - GameSettings.getScreenHeightOffset());

        searchText = new TextSprite(fontBold, "Search: _");
        searchText.setFill(Color.BLACK);
        searchText.setPosition(121, 92 - GameSettings.getScreenHeightOffset());

        SpriteSheet searchBarSheet = new SpriteSheet("SearchBar.png", 259, 24);
        searchBar = new Sprite(searchBarSheet);
        searchBar.setPosition(117, 85 - GameSettings.getScreenHeightOffset());

        getChildren().add(window);
        getChildren().add(window.getLayer());
        getChildren().add(searchBar);
        getChildren().add(searchText);
        getChildren().add(computer);
        getChildren().add(closeButton);
    }

    private void createMouse(){
        SpriteSheet spriteSheet = new SpriteSheet("mouse.png", 69, 52);
        mouse = new Sprite(spriteSheet);
        mouse.setPosition(400, 200);
        getChildren().add(mouse);
    }

    public Sprite getBackgroundSprite() {
        return backgroundSprite;
    }

    public Sprite getComputerSprite() {
        return computer;
    }

    public Sprite getCloseButton() {
        return closeButton;
    }

    public ScrollWindow getWindow() {
        return window;
    }

    public Sprite getMouse() {
        return mouse;
    }

    public Sprite getSearchBar() { return searchBar; }

    public TextSprite getSearchText() {
        return searchText;
    }

    public void setCodes(List<String> codes) {
        codeSprites.clear();
        for (String code : codes) {
            TextSprite sprite = new TextSprite(font, code);
            sprite.setFill(Color.BLACK);
            codeSprites.put(code, sprite);
        }
        showCodes(codes);
    }

    public void showCodes(List<String> visible) {
        window.clear();                                           // also scrolls back to the top
        int row = 0;
        for (String code : visible) {
            window.add(codeSprites.get(code), 4, 28 + row * 12);
            row++;
        }
    }

    public void setSearchText(String query) {
        searchText.setText("Search: " + query + "_");
    }
}
