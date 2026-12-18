package game.view;

import game.service.*;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public abstract class ComputerWindow {

    public static SpriteSheet frameSheet = new SpriteSheet("computerPage.png", 292, 232);
    public static SpriteSheet close = new SpriteSheet("closeWindow.png", 10, 10);
    public static SpriteSheet background = new SpriteSheet("computerBackground.png", 259, 193);

    protected static final int CLOSE_X = 260, CLOSE_Y = 14;
    protected static final int WINDOW_X = 12, WINDOW_Y = 25;

    protected final Font font;
    protected final double x, y;

    private final Sprite frame;
    private final Sprite closeButton;
    protected final ScrollWindow scrollWindow;

    protected ComputerWindow(Font font, double x, double y) {
        this.font = font;
        this.x = x;
        this.y = y;

        frame = new Sprite(frameSheet);
        frame.setPosition(x, y);

        closeButton = new Sprite(close);
        closeButton.setPosition(x + CLOSE_X, y + CLOSE_Y);

        scrollWindow = new ScrollWindow(background, 0);
        scrollWindow.setPosition(x + WINDOW_X, y + WINDOW_Y);
    }

    public void addTo(Pane parent) {
        parent.getChildren().add(scrollWindow);
        parent.getChildren().add(scrollWindow.getLayer());
        addExtrasTo(parent);                     // subclass parts, drawn above the text and below the frame
        parent.getChildren().add(frame);
        parent.getChildren().add(closeButton);
    }

    public BaseSprite[] followers() {
        List<BaseSprite> parts = new ArrayList<>(List.of(closeButton, scrollWindow));
        parts.addAll(extraFollowers());
        return parts.toArray(new BaseSprite[0]);
    }

    public void setVisible(boolean visible) {
        frame.setVisible(visible);
        closeButton.setVisible(visible);
        scrollWindow.setVisible(visible);
    }

    public boolean isVisible() {
        return frame.isVisible();
    }

    public Sprite getFrame() { return frame; }

    public Sprite getCloseButton() { return closeButton; }

    public ScrollWindow getScrollWindow() { return scrollWindow; }

    protected void addExtrasTo(Pane parent) { }

    protected List<BaseSprite> extraFollowers() { return List.of(); }
}