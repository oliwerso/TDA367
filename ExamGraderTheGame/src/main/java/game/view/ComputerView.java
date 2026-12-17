package game.view;

import game.service.*;
import javafx.scene.layout.Pane;

import java.util.List;

public class ComputerView extends Pane {
    private Sprite backgroundSprite;
    private Sprite mouse;

    private ComputerWindow codesWindow;
    private ComputerWindow answerKeyWindow;

    private final Font font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf", 8, 8, 8);
    private final Font fontBold = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf", 8, 8, 8);

    public ComputerView() {
        createBackground();
        createWindows();
        createMouse();
    }

    private void createBackground() {
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png", 480, 350);
        backgroundSprite = new Sprite(backgroundSheet);
        backgroundSprite.setPosition(0, -GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createWindows() {
        ComputerWindow.Sheets sheets = new ComputerWindow.Sheets(
                new SpriteSheet("computerPage.png", 292, 232),
                new SpriteSheet("closeWindow.png", 10, 10),
                new SpriteSheet("computerBackground.png", 259, 193),
                new SpriteSheet("SearchBar.png", 259, 24));

        codesWindow = new ComputerWindow(sheets, font, fontBold, true, 60, 20);
        answerKeyWindow = new ComputerWindow(sheets, font, fontBold, false, 130, 38);

        codesWindow.addTo(this);
        answerKeyWindow.addTo(this);
    }

    private void createMouse() {
        SpriteSheet spriteSheet = new SpriteSheet("mouse.png", 69, 52);
        mouse = new Sprite(spriteSheet);
        mouse.setPosition(400, 200);
        getChildren().add(mouse);
    }

    public void setCodes(List<String> codes) { codesWindow.setCodes(codes); }

    public void showCodes(List<String> visible) { codesWindow.showCodes(visible); }

    public void setSearchText(String query) { codesWindow.setSearchText(query); }

    public void setAnswerKey(String answerKey) { answerKeyWindow.setText(answerKey); }

    public Sprite getBackgroundSprite() { return backgroundSprite; }

    public Sprite getMouse() { return mouse; }

    public ComputerWindow getCodesWindow() { return codesWindow; }

    public ComputerWindow getAnswerKeyWindow() { return answerKeyWindow; }
}