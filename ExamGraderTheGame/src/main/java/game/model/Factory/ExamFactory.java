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


    public ExamFactory(List<AnswerSheet> AnswerSheets) {
        this.CSFactory = new CoverSheetFactory();
        this.examStatus = ExamStatus.PENDING;
        this.answerSheets = AnswerSheets;
    }
    public Exam CreateExam() {
        CoverSheet coverSheet = CSFactory.CreateCoverSheet(answerSheets.size(), answerSheets.size(),);
        this.exam = new Exam(CoverSheet,answerSheets, examStatus);
        return exam;
    }


}
