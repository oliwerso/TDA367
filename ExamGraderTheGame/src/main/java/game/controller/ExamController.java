package game.controller;

import game.model.Exam;
import game.service.Clickable;
import game.view.ExamView;
import javafx.scene.paint.Color;

public class ExamController {
    private final Exam exam;
    private final ExamView view;
    private int currentPaper = 0;
    private boolean isTurningPage = false;

    public ExamController(Exam exam, ExamView view) {
        this.exam = exam;
        this.view = view;

        setUpArrowListener();
    }

    private void setUpArrowListener() {
        Clickable.enable(view.getTurnPageForwardSprite(),
                this::turnPageForward, Color.WHITE);
    }



    private void turnPageForward() {
        if (isTurningPage || currentPaper >= view.getExamPageCount() - 1) {
            return;
        }

        isTurningPage = true;

        view.turnPageForward(currentPaper, () -> {
            currentPaper++;
            isTurningPage = false;
            view.showPage(currentPaper);
        });
    }

    private void turnPageBackward() {
        if (currentPaper > 0) {
            view.turnPageBackward(currentPaper);
            currentPaper--;
            view.showPage(currentPaper);
        }
    }
}
