package game.view;

import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentWindow extends ComputerWindow {
    private static final int SEARCHBAR_HEIGHT = 28;
    private static final int ROW_HEIGHT = 12;

    private final Sprite searchBar;
    private final TextSprite searchText;
    private final Map<String, TextSprite> codeSprites = new LinkedHashMap<>();
    public static SpriteSheet searchBarSheet = new SpriteSheet("SearchBar.png", 259, 24);

    public StudentWindow(Font font, Font fontBold, double x, double y) {
        super(font, x, y);

        searchBar = new Sprite(searchBarSheet);
        searchBar.setPosition(x + WINDOW_X, y + WINDOW_Y);

        searchText = new TextSprite(fontBold, "Search: _");
        searchText.setFill(Color.BLACK);
        searchText.setPosition(x + 16, y + 32);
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
        scrollWindow.clear();
        int row = 0;
        for (String code : visible) {
            scrollWindow.add(codeSprites.get(code), 4, SEARCHBAR_HEIGHT+ row * ROW_HEIGHT);
            row++;
        }
    }

    public void setSearchText(String query) {
        Media.setVolume("soundsgreat-keyboard-chspsil-146640.mp3", 0.4);
        Media.play("soundsgreat-keyboard-chspsil-146640.mp3");
        searchText.setText("Search: " + query + "_");
    }

    @Override
    protected void addExtrasTo(Pane parent) {
        parent.getChildren().add(searchBar);
        parent.getChildren().add(searchText);
    }

    @Override
    protected List<BaseSprite> extraFollowers() {
        return List.of(searchBar, searchText);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        searchBar.setVisible(visible);
        searchText.setVisible(visible);
    }

    public Sprite getSearchBar() { return searchBar; }

    public TextSprite getSearchText() { return searchText; }
}