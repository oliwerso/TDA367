package game.controller;

import game.model.Exam;
import game.service.Clickable;
import game.service.Draggable;
import game.service.Holdable;
import game.service.Sprite;
import game.view.ComputerView;
import game.view.ExamView;
import javafx.scene.paint.Color;

public class ComputerController {
    private final ComputerView view;

    public ComputerController(ComputerView view) {
        this.view = view;
        setUpListener();
    }

    private void setUpListener() {
        Draggable.moveWith(view.getComputerSprite(), Color.WHITE, view.getCloseButton());
    }
}
