package game.model.factory;

import game.model.*;
import game.model.generator.RandomGenerator;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ExamFactoryTest {

    @Test
    void createExam_createsExamWithCoverSheetAndAnswerSheets() throws Exception {
        List<Question> questions = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            questions.add(question("Correct " + i, "Incorrect " + i));
        }

        Level level = new Level(1, false, ExamType.MATH, 60, 1, Set.of());
        level.setDate(LocalDate.of(2026, 12, 14));
        Student student = new Student("Ada Lovelace", "MVE665-123-ABC");

        ExamFactory factory = new ExamFactory();
        seedExamFactoryRandomGenerator(factory, 0L);

        Exam exam = assertDoesNotThrow(() -> factory.createExam(level, student, questions));

        assertNotNull(exam);
        assertEquals(ExamType.MATH, exam.getExamCategory());
        assertNotNull(exam.getCoverSheet());
        assertEquals(questions.size(), exam.getAnswerSheets().size());
        assertEquals(questions.size(), exam.getCoverSheet().getAnsweredQuestions().size());
        assertEquals(questions.size(), exam.getCoverSheet().getSheetsAmount());
        assertEquals(student.getId(), exam.getCoverSheet().getStudentID());
        assertEquals(level.getDate(), exam.getCoverSheet().getDate());
        assertNotNull(exam.getExamStatus());
    }

    private void seedExamFactoryRandomGenerator(ExamFactory factory, long seed) throws Exception {
        Field generatorField = ExamFactory.class.getDeclaredField("Rg");
        generatorField.setAccessible(true);
        RandomGenerator generator = (RandomGenerator) generatorField.get(factory);

        Field randomField = RandomGenerator.class.getDeclaredField("random");
        randomField.setAccessible(true);
        Random random = (Random) randomField.get(generator);
        random.setSeed(seed);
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
