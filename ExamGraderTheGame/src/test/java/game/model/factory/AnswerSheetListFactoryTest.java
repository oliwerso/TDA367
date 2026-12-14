package game.model.factory;

import game.model.AnswerSheet;
import game.model.CalculationPart;
import game.model.Question;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnswerSheetListFactoryTest {

    @Test
    void createAnswerSheetList_createsOneSheetPerQuestionInOrder() {
        List<Question> questions = List.of(
                question("Q1", "A1"),
                question("Q2", "A2"),
                question("Q3", "A3")
        );

        List<AnswerSheet> sheets =
                new AnswerSheetListFactory().createAnswerSheetList(questions, "STUDENT-01");

        assertEquals(questions.size(), sheets.size());

        for (int i = 0; i < sheets.size(); i++) {
            AnswerSheet sheet = sheets.get(i);
            assertEquals("STUDENT-01", sheet.getAnonymousCode());
            assertEquals(i, sheet.getQuestionNumber());
            assertEquals(i + 1, sheet.getPageNumber());
            assertNotNull(sheet.getAnswer());
        }
    }

    @Test
    void createAnswerSheetList_withNoQuestions_returnsEmptyList() {
        List<AnswerSheet> sheets =
                new AnswerSheetListFactory().createAnswerSheetList(List.of(), "STUDENT-01");

        assertNotNull(sheets);
        assertTrue(sheets.isEmpty());
    }

    private Question question(String correct, String incorrect) {
        CalculationPart part = new CalculationPart();
        part.setPart(1);
        part.setCorrectAnswer(correct);
        part.setPossibleAnswers(List.of(correct, incorrect));

        Question question = new Question();
        question.setCalculationParts(List.of(part));
        return question;
    }
}
