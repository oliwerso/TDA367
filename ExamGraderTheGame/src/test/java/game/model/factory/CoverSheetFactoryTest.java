
package game.model.factory;

import game.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CoverSheetFactoryTest {

    private final CoverSheetFactory factory = new CoverSheetFactory();

    private final Student student =
            new Student("Ada Lovelace", "MVE665-123-ABC");

    private final LocalDate originalDate =
            LocalDate.of(2026, 12, 14);

    @BeforeEach
    void setUp() {
        factory.Probability = 1.0;
    }

    private Level createLevel(
            Set<RandomizationType> types,
            Set<RandomizationType> checkListContent) {

        Level level = new Level(
                1,
                false,
                ExamType.MATH,
                60,
                1,
                types,
                checkListContent
        );

        level.setDate(originalDate);
        return level;
    }

    private CoverSheet createCoverSheet(Level level) {
        return factory.createCoverSheet(
                level,
                student,
                new ArrayList<>(List.of(true, true, false, true)),
                8,
                "MVE665"
        );
    }

    @Test
    void noRandomization_preservesOriginalValues() {

        Level level = createLevel(Set.of(), Set.of());

        CoverSheet result = createCoverSheet(level);

        assertEquals(originalDate, result.getDate());
        assertEquals(student.getId(), result.getStudentID());
        assertEquals(8, result.getSheetsAmount());

        assertEquals(
                List.of(true, true, false, true),
                result.getAnsweredQuestions()
        );

        assertTrue(result.getInvigilatorApproval());
        assertTrue(result.getStudentApproval());
    }

    @Test
    void randomizeDate_generatesDateWithinAllowedRange() {

        Level level = createLevel(
                Set.of(RandomizationType.DATE),
                Set.of()
        );

        CoverSheet result = createCoverSheet(level);

        assertNotNull(result.getDate());

        assertFalse(result.getDate().isBefore(
                LocalDate.of(2020, 1, 1)));

        assertFalse(result.getDate().isAfter(
                LocalDate.of(2026, 12, 31)));
    }

    @Test
    void randomizeStudentId_generatesDifferentId() {

        Level level = createLevel(
                Set.of(RandomizationType.STUDENT_ID),
                Set.of()
        );

        CoverSheet result = createCoverSheet(level);

        assertNotEquals(student.getId(), result.getStudentID());
    }

    @Test
    void randomizeSheetsAmount_generatesValueWithinExpectedRange() {

        Level level = createLevel(
                Set.of(RandomizationType.SHEETS_AMOUNT),
                Set.of()
        );

        CoverSheet result = createCoverSheet(level);

        assertTrue(result.getSheetsAmount() >= 6);
        assertTrue(result.getSheetsAmount() <= 8);
    }

    @Test
    void randomizeAnsweredQuestions_changesOneAnswer() {

        Level level = createLevel(
                Set.of(RandomizationType.ANSWERS_AMOUNT),
                Set.of()
        );

        List<Boolean> original =
                List.of(true, true, false, true);

        List<Boolean> questions = new ArrayList<>(original);

        CoverSheet result = factory.createCoverSheet(
                level, student, questions, 8, "MVE665"
        );

        long differences = 0;

        for (int i = 0; i < original.size(); i++) {
            if (!original.get(i).equals(
                    result.getAnsweredQuestions().get(i))) {
                differences++;
            }
        }

        assertEquals(1, differences);
    }

    @Test
    void randomizeApprovals_generatesBooleanValues() {

        Level level = createLevel(
                Set.of(
                        RandomizationType.INVIGILATOR_APPROVAL,
                        RandomizationType.STUDENT_APPROVAL
                ),
                Set.of()
        );

        CoverSheet result = createCoverSheet(level);

        assertNotNull(result);
    }
}
