package game.model.generator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import game.model.generator.NumberGenerator;

class NumberGeneratorTest {

    @Test
    void generateAmountofSheet_returnsValueFromMaxMinusTwoThroughMax() {
        int max = 10;

        for (int i = 0; i < 100; i++) {
            int amount = NumberGenerator.generateAmountofSheet(max);

            assertTrue(amount >= max - 2);
            assertTrue(amount <= max);
        }
    }
}
