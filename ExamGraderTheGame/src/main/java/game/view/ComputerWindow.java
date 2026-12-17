package game.view;

import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ComputerWindow {

    public record Sheets(SpriteSheet frame, SpriteSheet close,
                         SpriteSheet background, SpriteSheet searchBar) { }

    private final Font font;
    private final boolean searchable;

    private final Sprite frame;
    private final Sprite closeButton;
    private final ScrollWindow scrollWindow;
    private final Sprite searchBar;          // null if not searchable
    private final TextSprite searchText;     // null if not searchable
    private final Map<String, TextSprite> codeSprites = new LinkedHashMap<>();

    public ComputerWindow(Sheets sheets, Font font, Font fontBold,
                          boolean searchable, double x, double y) {
        this.font = font;
        this.searchable = searchable;

        frame = new Sprite(sheets.frame());
        frame.setPosition(x, y);

        closeButton = new Sprite(sheets.close());
        closeButton.setPosition(x + 260, y + 14);

        scrollWindow = new ScrollWindow(sheets.background(), 0);
        scrollWindow.setPosition(x + 12, y + 25);

        if (searchable) {
            searchBar = new Sprite(sheets.searchBar());
            searchBar.setPosition(x + 12, y + 25);

            searchText = new TextSprite(fontBold, "Search: _");
            searchText.setFill(Color.BLACK);
            searchText.setPosition(x + 16, y + 32);
        } else {
            searchBar = null;
            searchText = null;
        }
    }

    public void addTo(Pane parent) {
        parent.getChildren().add(scrollWindow);
        parent.getChildren().add(scrollWindow.getLayer());
        if (searchable) {
            parent.getChildren().add(searchBar);
            parent.getChildren().add(searchText);
        }
        parent.getChildren().add(frame);
        parent.getChildren().add(closeButton);
    }


    public void setCodes(List<String> codes) {
        requireSearchable();
        codeSprites.clear();
        for (String code : codes) {
            TextSprite sprite = new TextSprite(font, code);
            sprite.setFill(Color.BLACK);
            codeSprites.put(code, sprite);
        }
        showCodes(codes);
    }

    /** Shows only these codes, in this order. Called on every search change. */
    public void showCodes(List<String> visible) {
        requireSearchable();
        scrollWindow.clear();   // also scrolls back to the top
        int row = 0;
        for (String code : visible) {
            scrollWindow.add(codeSprites.get(code), 4, 28 + row * 12);
            row++;
        }
    }

    public void setSearchText(String query) {
        requireSearchable();
        searchText.setText("Search: " + query + "_");
    }


    public void setText(String text) {
        scrollWindow.clear();
        TextSprite sprite = new TextSprite(font, text);
        sprite.setFill(Color.BLACK);
        scrollWindow.add(sprite, 4, 4);
    }

    public BaseSprite[] followers() {
        if (searchable) {
            return new BaseSprite[]{closeButton, scrollWindow, searchBar, searchText};
        }
        return new BaseSprite[]{closeButton, scrollWindow};
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
        closeButton.setVisible(visible);
        scrollWindow.setVisible(visible);
        if (searchable) {
            searchBar.setVisible(visible);
            searchText.setVisible(visible);
        }
    }

    public boolean isVisible() {
        return frame.isVisible();
    }

    public boolean isSearchable() {
        return searchable;
    }

    public Sprite getFrame() { return frame; }

    public Sprite getCloseButton() { return closeButton; }

    public ScrollWindow getScrollWindow() { return scrollWindow; }

    private void requireSearchable() {
        if (!searchable) throw new IllegalStateException("This window has no search");
    }
}