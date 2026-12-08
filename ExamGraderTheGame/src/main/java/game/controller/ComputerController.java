package game.controller;

import game.model.Exam;
import game.service.*;
import game.view.ComputerView;
import game.view.ExamView;
import javafx.scene.paint.Color;

public class ComputerController {
    private final ComputerView view;

    public ComputerController(ComputerView view, Runnable closeView) {
        this.view = view;
        setUpListener(closeView);
    }

    private void setUpListener(Runnable closeView) {
        Draggable.moveWith(view.getComputerSprite(), Color.WHITE, view.getCloseButton(), view.getWindow());
        Clickable.enable(view.getCloseButton(), closeView);
        Draggable.enable(view.getMouse(), Color.WHITE);
        Clickable.enable(view.getMouse(), () -> Media.play("universfield-computer-mouse-click-352734.mp3"), Color.WHITE);
    }
}
