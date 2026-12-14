package game.model.factory;

import game.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoverSheetFactoryTest {

    @Test
    void createCoverSheet_withoutRandomization_preservesProvidedValues() {
        LocalDate date = LocalDate.of(2026, 12, 14);
        Level level = levelWith(date, EnumSet.noneOf(RandomizationType.class));
        Student student = new Student("Ada Lovelace", "MVE665-123-ABC");
        List<Boolean> answered = new ArrayList<>(List.of(true, false, true));

        CoverSheetFactory factory = new CoverSheetFactory();
        factory.Probability = 1.0; // No field is eligible because the level has no randomization types.

        CoverSheet cover = factory.createCoverSheet(level, student, answered, 3, "MVE665");

        assertEquals(answered, cover.getAnsweredQuestions());
        assertEquals(3, cover.getSheetsAmount());
        assertTrue(cover.getInvigilatorApproval());
        assertTrue(cover.getStudentApproval());
        assertEquals(student.getId(), cover.getStudentID());
        assertEquals(date, cover.getDate());
    }

    @Test
    void createCoverSheet_withZeroRandomizationProbability_preservesValues() {
        LocalDate date = LocalDate.of(2026, 10, 1);
        Level level = levelWith(date, EnumSet.allOf(RandomizationType.class));
        Student student = new Student("Ada Lovelace", "MVE665-123-ABC");
        List<Boolean> answered = new ArrayList<>(List.of(true, false, true));

        CoverSheetFactory factory = new CoverSheetFactory();
        factory.Probability = 0.0;

        CoverSheet cover = factory.createCoverSheet(level, student, answered, 4, "MVE665");

        assertEquals(answered, cover.getAnsweredQuestions());
        assertEquals(4, cover.getSheetsAmount());
        assertTrue(cover.getInvigilatorApproval());
        assertTrue(cover.getStudentApproval());
        assertEquals(student.getId(), cover.getStudentID());
        assertEquals(date, cover.getDate());
    }

    private Level levelWith(LocalDate date, java.util.Set<RandomizationType> types) {
        Level level = new Level(1, false, ExamType.MATH, 60, 1, types);
        level.setDate(date);
        return level;
    }
}
