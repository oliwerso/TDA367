package game.model.Factory;

import game.model.*;

import java.util.List;

public class ExamFactory {
    Exam exam;
    protected CoverSheetFactory CSFactory;
    protected AnswerSheetFactory ASFactory;

    private ExamStatus examStatus;
    List<Student> students;
    List<AnswerSheet> answerSheets;

    public ExamFactory(List<AnswerSheet> AnswerSheets, ExamStatus examStatus) {
        this.CSFactory = new CoverSheetFactory();
        //TODO: Avgör vem som ska behandla lista av students.
        this.answerSheets = AnswerSheets;
    }
    public Exam CreateExam(Level level) {
        CoverSheet coverSheet = CSFactory.CreateCoverSheet(level,);
        this.exam = new Exam(CoverSheet,answerSheets, examStatus);
        return exam;
    }


}
