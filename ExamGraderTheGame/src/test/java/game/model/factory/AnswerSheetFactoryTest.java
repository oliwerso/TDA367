package game.model.factory;

import game.model.AnswerSheet;
import game.model.CalculationPart;
import game.model.Question;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnswerSheetFactoryTest {

    @Test
    void createAnswerSheet_preservesMetadataAndCreatesAnswer() {
        Question question = questionWithTwoParts();
        AnswerSheet sheet = new AnswerSheetFactory()
                .createAnswerSheet(4, question, 2, "ANON-123");

        assertNotNull(sheet);
        assertEquals("ANON-123", sheet.getAnonymousCode());
        assertEquals(2, sheet.getPageNumber());
        assertEquals(4, sheet.getQuestionNumber());
        assertNotNull(sheet.getAnswer());
        assertNotNull(sheet.getAnswer().getAnswer());
        assertFalse(sheet.getAnswer().getAnswer().isBlank());
    }

    @Test
    void getAnswer_returnsAnswersBasedOnQuestionParts() {
        Question question = questionWithTwoParts();
        var answer = new AnswerSheetFactory().getAnswer(question);

        String[] chosenParts = answer.getAnswer().split("\\n => ");
        assertEquals(2, chosenParts.length);
        assertTrue(List.of("2", "3").contains(chosenParts[0]));
        assertTrue(List.of("4", "5").contains(chosenParts[1]));
        assertEquals(
                chosenParts[0].equals("2") && chosenParts[1].equals("4"),
                answer.getIsCorrect()
        );
    }

    private Question questionWithTwoParts() {
        CalculationPart first = new CalculationPart();
        first.setPart(1);
        first.setCorrectAnswer("2");
        first.setPossibleAnswers(List.of("2", "3"));

        CalculationPart second = new CalculationPart();
        second.setPart(2);
        second.setCorrectAnswer("4");
        second.setPossibleAnswers(List.of("4", "5"));

        Question question = new Question();
        question.setQuestion("Test question");
        question.setCalculationParts(List.of(first, second));
        return question;
    }
}
