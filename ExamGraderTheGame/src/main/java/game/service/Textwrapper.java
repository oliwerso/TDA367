package game.service;

import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;

class TextWrapper {




    private List<String> wrapText(String text, double maxWidth, Font font) {
        List<String> lines = new ArrayList<>();

        // Bevara manuella radbrytningar, exempelvis före =>
        String[] paragraphs = text.split("\\R", -1);

        for (String paragraph : paragraphs) {

            String[] words = paragraph.split("\\s+");

            String currentLine = "";

            for (String word : words) {

                String candidate = currentLine.isEmpty()
                        ? word
                        : currentLine + " " + word;

                // Om hela ordet får plats på raden
                if (getTextWidth(candidate, font) <= maxWidth) {
                    currentLine = candidate;
                } else {

                    // Spara den nuvarande raden
                    if (!currentLine.isEmpty()) {
                        lines.add(currentLine);
                        currentLine = "";
                    }

                    // Om ordet är för långt för en egen rad
                    if (getTextWidth(word, font) > maxWidth) {

                        List<String> parts = splitLongWord(word, maxWidth, font);

                        // Lägg alla delar utom den sista på egna rader
                        for (int i = 0; i < parts.size() - 1; i++) {
                            lines.add(parts.get(i));
                        }

                        // Sista delen kan kombineras med nästa ord
                        currentLine = parts.get(parts.size() - 1);

                    } else {
                        currentLine = word;
                    }
                }
            }

            // Lägg till sista raden i stycket
            if (!currentLine.isEmpty()) {
                lines.add(currentLine);
            }
        }

        return lines;
    }

    private List<String> splitLongWord(
            String word, double maxWidth, Font font) {

        List<String> parts = new ArrayList<>();
        String currentPart = "";

        for (char c : word.toCharArray()) {

            String candidate = currentPart + c;

            if (getTextWidth(candidate, font) <= maxWidth) {
                currentPart = candidate;
            } else {

                if (!currentPart.isEmpty()) {
                    parts.add(currentPart);
                }

                currentPart = String.valueOf(c);
            }
        }

        if (!currentPart.isEmpty()) {
            parts.add(currentPart);
        }

        return parts;
    }


    private double getTextWidth(String text, Font font) {
        Text helper = new Text(text);
        helper.setFont(font);

        return helper.getLayoutBounds().getWidth();
    }
}
