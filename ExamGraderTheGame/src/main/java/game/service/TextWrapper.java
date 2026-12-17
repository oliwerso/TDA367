
package game.service;

import java.util.ArrayList;
import java.util.List;

public class TextWrapper {

    public List<String> wrapText(String text, double maxWidth, Font font) {
        List<String> lines = new ArrayList<>();

        // Preserve manual line breaks, e.g. before =>
        String[] paragraphs = text.split("\\R", -1);

        for (String paragraph : paragraphs) {

            String[] words = paragraph.trim().isEmpty()
                    ? new String[0]
                    : paragraph.trim().split("\\s+");

            String currentLine = "";

            for (String word : words) {

                String candidate = currentLine.isEmpty()
                        ? word
                        : currentLine + " " + word;

                // Check if the complete word fits in the current line
                if (getTextWidth(candidate, font) <= maxWidth) {
                    currentLine = candidate;
                    continue;
                }

                // Save the current line
                if (!currentLine.isEmpty()) {
                    lines.add(currentLine);
                    currentLine = "";
                }

                // check if the word fits by itself on an empty line
                if (getTextWidth(word, font) <= maxWidth) {
                    currentLine = word;
                } else {

                    // Split the long word using hyphens
                    List<String> parts = splitLongWord(word, maxWidth, font);

                    // Add all parts except the last one
                    for (int i = 0; i < parts.size() - 1; i++) {
                        lines.add(parts.get(i));
                    }

                    // Keep the last part for the next word
                    currentLine = parts.get(parts.size() - 1);
                }
            }

            // Add the final line of the paragraph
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

            // Reserve space for a dash if the word continues
            if (getTextWidth(candidate + "-", font) <= maxWidth) {
                currentPart = candidate;
            } else {

                if (!currentPart.isEmpty()) {
                    parts.add(currentPart + "-");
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
        TextSprite measurement = new TextSprite(font, text);
        return measurement.getLayoutBounds().getWidth();
    }
}
