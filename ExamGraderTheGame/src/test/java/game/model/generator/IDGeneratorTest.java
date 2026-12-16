package game.model.generator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import game.model.generator.IDGenerator;

class IDGeneratorTest {


    @Test
    void generateChars_returnsThreeUppercaseLetters() {
        assertTrue(IDGenerator.generateChars().matches("[A-Z]{3}"));
    }

    @Test
    void generateInts_returnsThreeDigits() {
        assertTrue(IDGenerator.generateInts().matches("\\d{3}"));
    }

    @Test
    void generateID_usesCategoryAndExpectedFormat() {
        String id = IDGenerator.generateID("TDA367");

        assertTrue(id.matches("TDA367-\\d{3}-[A-Z]{3}"));
    }

    @Test
    void generateIncorrectID_changesOneCharacterAfterCategoryPrefix() {
        String original = "TDA367-123-ABC";
        String changed = IDGenerator.generateIncorrectID(original, "TDA367");

        assertEquals(original.length(), changed.length());
        assertTrue(changed.startsWith("TDA367-"));
        assertNotEquals(original, changed);

        int differences = 0;
        for (int i = 0; i < original.length(); i++) {
            if (original.charAt(i) != changed.charAt(i)) {
                differences++;
            }
        }
        assertEquals(1, differences);
    }
}
