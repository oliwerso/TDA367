package game.controller;

import game.model.Exam;
import game.service.Clickable;
import game.service.Sprite;
import game.view.ExamView;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.Map;

public class ExamController {
    private final Exam exam;
    private final ExamView view;
    private int currentPaper = 0;
    private boolean isTurningPage = false;

    public ExamController(Exam exam, ExamView view) {
        this.exam = exam;
        this.view = view;

        setUpListener();
    }

    private void setUpListener() {
        Clickable.enable(view.getTurnPageForwardSprite(), this::turnPageForward, Color.WHITE);

        List<Sprite> buttons = view.getCheckButtons();
        for (int i = 0; i < buttons.size(); i++) {
            final int index = i;                           // the lambda needs its own copy of i
            Clickable.enable(buttons.get(i), () -> toggleCheck(index), Color.WHITE);
        }
    }

    private void turnPageForward() {
        if (isTurningPage) {
            return;
        }
        isTurningPage = true;

        if (currentPaper == view.getExamPageCount() - 1) {
            view.showPage(0);
            currentPaper = 0;
            isTurningPage = false;
            return;
        }

        view.turnPageForward(currentPaper, () -> {
            currentPaper++;
            isTurningPage = false;
            view.showPage(currentPaper);
        });
    }

    public void toggleMark(int index) {
        Sprite button = view.getCheckButtons().get(index);

        var marks = view.getMarks();
        Sprite existing = marks.remove(button);
        if (existing != null) {
            view.getChildren().remove(existing);               // already checked: remove it
            return;
        }

        Sprite mark = new Sprite(view.getMarkSpriteSheet());
        mark.setLayoutX(button.getLayoutX());             // same spot as the button
        mark.setLayoutY(button.getLayoutY());
        mark.setMouseTransparent(true);                   // clicks and hover reach the button underneath
        marks.put(button, mark);
        view.getChildren().add(mark);
    }

    private void toggleCheck(int index) {
        toggleMark(index);
    }
}
