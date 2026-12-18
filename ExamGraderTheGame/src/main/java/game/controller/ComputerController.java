package game.controller;

import game.model.Student;
import game.service.*;
import game.view.ComputerView;
import game.view.ComputerWindow;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.List;

public class ComputerController {
    private final ComputerView view;
    private final List<String> codes;
    private final StringBuilder query = new StringBuilder();

    public ComputerController(ComputerView view, List<String> codes,
                              String answerKey, Runnable closeView) {
        this.view = view;
        this.codes = codes;

        view.setCodes(codes);
        view.setSearchText("");
        view.setAnswerKey("Answer key:\n\nAmount of correct questions to pass: 3/4\n\n" + answerKey);

        setUpWindow(view.getStudentWindow(), closeView);
        setUpWindow(view.getAnswerKeyWindow(), closeView);
        setUpMouse();
        setUpSearch();
    }

    private void setUpWindow(ComputerWindow window, Runnable closeView) {
        Draggable.moveWith(window.getFrame(), Color.WHITE, window.followers());

        Clickable.enable(window.getCloseButton(), () -> {
            closeView.run();
        });
    }

    private void setUpMouse() {
        Draggable.enable(view.getMouse(), Color.WHITE);
        Clickable.enable(view.getMouse(),
                () -> Media.play("universfield-computer-mouse-click-352734.mp3"), Color.WHITE);
    }

    private void setUpSearch() {
        view.setFocusTraversable(true);
        view.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> view.requestFocus());

        view.setOnKeyTyped(e -> {
            if (!view.getStudentWindow().isVisible()) return;

            String ch = e.getCharacter();
            if (ch.isEmpty() || ch.charAt(0) < 32 || ch.charAt(0) == 127) return;   // ignore backspace, enter
            if (query.length() >= 14) return;

            query.append(ch);
            refresh();
        });

        view.setOnKeyPressed(e -> {
            if (!view.getStudentWindow().isVisible()) return;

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

    /**
     * True if the letters of the query appear in the code in the same order,
     * not necessarily next to each other. An empty query matches everything.
     */
    private static boolean matches(String code, String query) {
        String c = code.toLowerCase();
        String q = query.toLowerCase();
        int next = 0;   // next query letter we are looking for
        for (int i = 0; i < c.length() && next < q.length(); i++) {
            if (c.charAt(i) == q.charAt(next)) next++;
        }
        return next == q.length();
    }
}