package game.model.generator;

import game.model.Answer;
import game.model.AnswerSheet;
import game.model.ExamStatus;
import org.junit.jupiter.api.Test;
import game.model.generator.ExamStatusGenerator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExamStatusGeneratorTest {

    private final ExamStatusGenerator generator = new game.model.generator.ExamStatusGenerator();

    @Test
    void generate_returnsPassedAtExactlySixtyPercentCorrect() {
        List<AnswerSheet> sheets = List.of(
                sheet(true), sheet(true), sheet(true), sheet(false), sheet(false)
        );

        assertEquals(ExamStatus.PASSED, generator.generate(sheets));
    }

    @Test
    void generate_returnsPassedWhenMoreThanSixtyPercentAreCorrect() {
        List<AnswerSheet> sheets = List.of(
                sheet(true), sheet(true), sheet(true), sheet(true), sheet(false)
        );

        assertEquals(ExamStatus.PASSED, generator.generate(sheets));
    }

    @Test
    void generate_returnsFailedBelowSixtyPercentCorrect() {
        List<AnswerSheet> sheets = List.of(
                sheet(true), sheet(true), sheet(false), sheet(false), sheet(false)
        );

        assertEquals(ExamStatus.FAILED, generator.generate(sheets));
    }

    @Test
    void generate_returnsFailedForEmptyListWithCurrentImplementation() {
        assertEquals(ExamStatus.FAILED, generator.generate(List.of()));
    }

    private AnswerSheet sheet(boolean correct) {
        return new AnswerSheet("ANON", new Answer("answer", correct), 1, 1, correct);
    }
}
