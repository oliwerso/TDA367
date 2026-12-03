package game.model.Factory;

import game.model.*;

import java.util.List;

public class ExamFactory {
    Exam exam;
    protected CoverSheetFactory CSFactory;
    protected AnswerSheetFactory ASFactory;

    private ExamStatus examStatus;
    List<Student> students;


    public ExamFactory(ExamStatus examStatus) {
        this.CSFactory = new CoverSheetFactory();
        this.ASFactory = new AnswerSheetFactory();
    }

    public Exam CreateExam(Level level, Student student, Boolean invigilatorApproval, List<AnswerSheet> answerSheets) {


        CoverSheet coverSheet = CSFactory.CreateCoverSheet(level, answerSheets,student,invigilatorApproval);
        this.exam = new Exam(coverSheet,answerSheets, examStatus,level.getDate(), level.getExamType());
        return exam;
    }





}
