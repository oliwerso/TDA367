package game.model.generator;

import org.junit.jupiter.api.Test;
import game.model.generator.DateGenerator;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DateGeneratorTest {

    @Test
    void generate_returnsDateWithinConfiguredRange() {
        DateGenerator generator = new DateGenerator();
        LocalDate minimum = LocalDate.of(2020, 1, 1);
        LocalDate maximum = LocalDate.of(2026, 12, 31);

        for (int i = 0; i < 100; i++) {
            LocalDate generated = generator.Generate();

            assertNotNull(generated);
            assertFalse(generated.isBefore(minimum));
            assertFalse(generated.isAfter(maximum));
        }
    }
}
