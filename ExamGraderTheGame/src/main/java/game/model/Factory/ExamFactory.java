package game.model.Factory;

import game.model.CoverSheet;
import game.model.Exam;
import game.model.ExamStatus;
import game.model.Student;

import java.util.List;

public class ExamFactory {
    Exam exam;
    CoverSheet coverSheet;
    ExamStatus examStatus;
    List<Student> students;

    public Exam CreateExam(Exam exam, CoverSheet coverSheet, ExamStatus examStatus) {

    }
}
