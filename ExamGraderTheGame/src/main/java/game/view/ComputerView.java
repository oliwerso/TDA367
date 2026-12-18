package game.view;

import game.model.RandomizationType;
import game.service.*;
import javafx.scene.layout.Pane;

import java.util.List;

public class ComputerView extends Pane {
    private Sprite backgroundSprite;
    private Sprite mouse;

    private StudentWindow studentWindow;
    private AnswerKeyWindow answerKeyWindow;

    private final Font font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf", 8, 8, 8);
    private final Font fontBold = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf", 8, 8, 8);

    public ComputerView(boolean showStudentId) {
        createBackground();
        createWindows(showStudentId);
        createMouse();
    }

    private void createBackground() {
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png", 480, 350);
        backgroundSprite = new Sprite(backgroundSheet);
        backgroundSprite.setPosition(0, -GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createWindows(boolean showStudentId) {
        studentWindow = new StudentWindow(font, fontBold, 130, 38);
        answerKeyWindow = new AnswerKeyWindow(font, 60, 20);

        answerKeyWindow.addTo(this);
        if (showStudentId)
            studentWindow.addTo(this);
    }

    private void createMouse() {
        SpriteSheet spriteSheet = new SpriteSheet("mouse.png", 69, 52);
        mouse = new Sprite(spriteSheet);
        mouse.setPosition(400, 200);
        getChildren().add(mouse);
    }


    public void setCodes(List<String> codes) { studentWindow.setCodes(codes); }

    public void showCodes(List<String> visible) { studentWindow.showCodes(visible); }

    public void setSearchText(String query) { studentWindow.setSearchText(query); }

    public void setAnswerKey(String answerKey) { answerKeyWindow.setText(answerKey); }


    public Sprite getBackgroundSprite() { return backgroundSprite; }

    public Sprite getMouse() { return mouse; }

    public StudentWindow getStudentWindow() { return studentWindow; }

    public AnswerKeyWindow getAnswerKeyWindow() { return answerKeyWindow; }
}