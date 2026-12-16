
package game.model.factory;

import game.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ExamFactoryTest {

    @Test
    void createExam_createsExamWithCorrectStructure() {

        List<Question> questions = createQuestions(8);

        Level level = new Level(
                1,
                false,
                ExamType.MATH,
                60,
                1,
                Set.of(),
                Set.of()
        );

        level.setDate(LocalDate.of(2026, 12, 14));

        Student student = new Student(
                "Ada Lovelace",
                "MVE665-123-ABC"
        );

        ExamFactory factory = new ExamFactory();

        // Disable cover sheet randomization.
        factory.CsFactory.Probability = 0.0;

        Exam exam = assertDoesNotThrow(
                () -> factory.createExam(level, student, questions)
        );

        assertNotNull(exam);

        // Exam properties
        assertEquals(ExamType.MATH, exam.getExamCategory());
        assertNotNull(exam.getExamStatus());

        // Cover sheet
        assertNotNull(exam.getCoverSheet());

        assertEquals(
                student.getId(),
                exam.getCoverSheet().getStudentID()
        );

        assertEquals(
                level.getDate(),
                exam.getCoverSheet().getDate()
        );

        assertEquals(
                questions.size(),
                exam.getCoverSheet().getSheetsAmount()
        );

        // Answer sheets
        assertNotNull(exam.getAnswerSheets());

        assertEquals(
                questions.size(),
                exam.getAnswerSheets().size()
        );

        for (int i = 0; i < exam.getAnswerSheets().size(); i++) {

            AnswerSheet sheet = exam.getAnswerSheets().get(i);

            assertNotNull(sheet);
            assertNotNull(sheet.getAnswer());

            assertEquals(student.getId(), sheet.getAnonymousCode());
            assertEquals(i, sheet.getQuestionNumber());
            assertEquals(i + 1, sheet.getPageNumber());
        }
    }

    private List<Question> createQuestions(int amount) {

        List<Question> questions = new ArrayList<>();

        for (int i = 0; i < amount; i++) {

            CalculationPart part = new CalculationPart();

            part.setPart(1);
            part.setCorrectAnswer("Correct " + i);

            part.setPossibleAnswers(
                    List.of("Correct " + i, "Incorrect " + i)
            );

            Question question = new Question();

            question.setCalculationParts(List.of(part));

            questions.add(question);
        }

        return questions;
    }
}
