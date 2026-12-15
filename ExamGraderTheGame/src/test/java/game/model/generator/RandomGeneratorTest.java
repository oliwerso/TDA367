package game.model.generator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import game.model.generator.RandomGenerator;
class RandomGeneratorTest {

    private final RandomGenerator generator = new RandomGenerator();

    @Test
    void happens_withZeroProbabilityAlwaysReturnsFalse() {
        for (int i = 0; i < 100; i++) {
            assertFalse(generator.happens(0.0));
        }
    }

    @Test
    void happens_withProbabilityOneAlwaysReturnsTrue() {
        for (int i = 0; i < 100; i++) {
            assertTrue(generator.happens(1.0));
        }
    }

    @Test
    void generateBoolean_returnsBooleanValues() {
        boolean sawTrue = false;
        boolean sawFalse = false;

        for (int i = 0; i < 100; i++) {
            if (generator.generateBoolean()) {
                sawTrue = true;
            } else {
                sawFalse = true;
            }
        }

        assertTrue(sawTrue);
        assertTrue(sawFalse);
    }

    @Test
    void generateInt_returnsValueInsideInclusiveBounds() {
        for (int i = 0; i < 500; i++) {
            int value = generator.generateInt(3, 7);

            assertTrue(value >= 3);
            assertTrue(value <= 7);
        }
    }

    @Test
    void generateInt_throwsWhenBoundsAreInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> generator.generateInt(7, 3));
    }
}
