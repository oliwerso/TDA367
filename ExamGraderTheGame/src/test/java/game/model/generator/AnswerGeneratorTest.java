package game.model.generator;

import game.model.Answer;
import game.model.CalculationPart;
import game.model.Question;
import org.junit.jupiter.api.Test;
import game.model.generator.AnswerGenerator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnswerGeneratorTest {

    @Test
    void getRandomQuestion_returnsAQuestionLoadedFromResource() {
        Question question = new AnswerGenerator("game/questions.json").getRandomQuestion();

        assertNotNull(question);
        assertNotNull(question.getQuestion());
        assertFalse(question.getQuestion().isBlank());
        assertNotNull(question.getCalculationParts());
        assertFalse(question.getCalculationParts().isEmpty());
    }

    @Test
    void createAnswer_choosesAnAllowedAnswerForEveryCalculationPart() {
        Question question = questionWithTwoParts();
        AnswerGenerator generator = new AnswerGenerator("game/questions.json");

        for (int attempt = 0; attempt < 30; attempt++) {
            Answer answer = generator.createAnswer(question);
            String[] chosen = answer.getAnswer().split("\\n => ");

            assertEquals(2, chosen.length);
            assertTrue(List.of("right-1", "wrong-1").contains(chosen[0]));
            assertTrue(List.of("right-2", "wrong-2").contains(chosen[1]));

            boolean allCorrect = chosen[0].equals("right-1") && chosen[1].equals("right-2");
            assertEquals(allCorrect, answer.getIsCorrect());
        }
    }

    @Test
    void createAnswer_whenNoIncorrectOptionsExist_stillUsesCorrectAnswer() {
        CalculationPart part = new CalculationPart();
        part.setPart(1);
        part.setCorrectAnswer("only-option");
        part.setPossibleAnswers(List.of("only-option"));

        Question question = new Question();
        question.setCalculationParts(List.of(part));

        Answer answer = new AnswerGenerator("game/questions.json").createAnswer(question);

        assertEquals("only-option", answer.getAnswer());
        assertTrue(answer.getIsCorrect());
    }

    private Question questionWithTwoParts() {
        CalculationPart first = new CalculationPart();
        first.setPart(1);
        first.setCorrectAnswer("right-1");
        first.setPossibleAnswers(List.of("right-1", "wrong-1"));

        CalculationPart second = new CalculationPart();
        second.setPart(2);
        second.setCorrectAnswer("right-2");
        second.setPossibleAnswers(List.of("right-2", "wrong-2"));

        Question question = new Question();
        question.setCalculationParts(List.of(first, second));
        return question;
    }
}
