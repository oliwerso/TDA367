package game.model.factory;

import game.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentFactoryTest {

    @Test
    void createStudent_generatesNameAndFormattedId() {
        Student student = new StudentFactory().createStudent("MVE665");

        assertNotNull(student);
        assertNotNull(student.getName());
        assertTrue(student.getName().matches("\\S+ \\S+"));
        assertTrue(student.getId().matches("MVE665-\\d{3}-[A-Z]{3}"));
    }

    @Test
    void createStudent_usesProvidedExamCategoryInId() {
        Student student = new StudentFactory().createStudent("TDA367");

        assertTrue(student.getId().startsWith("TDA367-"));
    }
}
