package game.model;

import java.time.LocalDate;
import java.util.List;

public class Exam {
    private final CoverSheet coverSheet;
    private final List<AnswerSheet> answerSheets;
    private ExamStatus examStatus;
    //private final LocalDate date; // behövs inte?? finns redan coverSheet??
    private final ExamType examCategory;

    public Exam(CoverSheet coverSheet, List<AnswerSheet> answerSheets, ExamStatus examStatus, /*LocalDate date,*/ ExamType examCategory) {
        this.coverSheet = coverSheet;
        this.answerSheets = answerSheets;
        this.examStatus = examStatus;
        //this.date = date;
        this.examCategory = examCategory;
    }

    public CoverSheet getCoverSheet() {return coverSheet;}
    public List<AnswerSheet> getAnswerSheets() {return answerSheets;}

    public ExamStatus getExamStatus() {return examStatus;}
    public void setExamStatus(ExamStatus examStatus) {this.examStatus = examStatus;}

    //public LocalDate getDate() {return date;}
    public ExamType getExamCategory() {return examCategory;}
}
