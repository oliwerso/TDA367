package game.model.generator;

import game.model.ExamType;
import org.junit.jupiter.api.Test;
import game.model.generator.CategoryGenerator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CategoryGeneratorTest {

    @Test
    void generate_mapsProgrammingToTda367() {
        assertEquals("TDA367", CategoryGenerator.generate(ExamType.PROGRAMMING));
    }

    @Test
    void generate_mapsMathToMve665() {
        assertEquals("MVE665", CategoryGenerator.generate(ExamType.MATH));
    }

    @Test
    void generate_mapsMultipleChoiceToMul123() {
        assertEquals("MUL123", CategoryGenerator.generate(ExamType.MULTI_CHOICE));
    }
}
