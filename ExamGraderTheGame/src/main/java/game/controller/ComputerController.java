package game.controller;

import game.model.Exam;
import game.service.*;
import game.view.ComputerView;
import game.view.ExamView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.List;

public class ComputerController {
    private final ComputerView view;
    private final List<String> codes;
    private final StringBuilder query = new StringBuilder();

    public ComputerController(ComputerView view, List<String> codes, Runnable closeView) {
        this.view = view;
        this.codes = codes;
        view.setCodes(codes);
        view.setSearchText("");
        setUpListener(closeView);
        setUpSearch();
    }

    private void setUpListener(Runnable closeView) {
        Draggable.moveWith(view.getComputerSprite(), Color.WHITE, view.getCloseButton(), view.getWindow(), view.getSearchBar(), view.getSearchText());
        Clickable.enable(view.getCloseButton(), closeView);
        Draggable.enable(view.getMouse(), Color.WHITE);
        Clickable.enable(view.getMouse(), () -> Media.play("universfield-computer-mouse-click-352734.mp3"), Color.WHITE);
    }

    private void setUpSearch() {
        view.setFocusTraversable(true);                           // a Pane needs this to receive key events
        view.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> view.requestFocus());   // any click gives it focus

        view.setOnKeyTyped(e -> {
            String ch = e.getCharacter();
            if (ch.isEmpty() || ch.charAt(0) < 32 || ch.charAt(0) == 127) return;   // ignore backspace, enter, etc.
            if (query.length() >= 14) return;
            query.append(ch);
            refresh();
        });

        view.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.BACK_SPACE && query.length() > 0) {
                query.deleteCharAt(query.length() - 1);
                refresh();
            }
        });
    }

    private void refresh() {
        List<String> matches = codes.stream()
                .filter(code -> matches(code, query.toString()))
                .toList();
        view.showCodes(matches);
        view.setSearchText(query.toString());
    }

    private static boolean matches(String code, String query) {
        String c = code.toLowerCase();
        String q = query.toLowerCase();
        int next = 0;
        for (int i = 0; i < c.length() && next < q.length(); i++) {
            if (c.charAt(i) == q.charAt(next)) next++;
        }
        return next == q.length();
    }
}
