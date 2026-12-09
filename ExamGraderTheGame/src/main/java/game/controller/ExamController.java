package game.controller;

import game.model.Exam;
import game.service.Clickable;
import game.service.Media;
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

        setUpListener();
    }

    private void setUpListener() {
        Clickable.enable(view.getTurnPageForwardSprite(), this::turnPageForward, Color.WHITE);
    }

    private void turnPageForward() {
        Media.play("freesound_community-pageturn-102978.mp3");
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
}
