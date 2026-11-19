package game.model;

import java.util.List;

public class Exam {
    private CoverSheet coverSheet;
    private List<AnswerSheet> answerSheets;
    private ExamStatus examStatus;

    public Exam(CoverSheet coverSheet, List<AnswerSheet> answerSheets, ExamStatus examStatus) {
        this.coverSheet = coverSheet;
        this.answerSheets = answerSheets;
        this.examStatus = examStatus;
    }

    public CoverSheet getCoverSheet() {return coverSheet;}
    public void setCoverSheet(CoverSheet coverSheet) {this.coverSheet = coverSheet;}

    public List<AnswerSheet> getAnswerSheets() {return answerSheets;}
    public void setAnswerSheets(List<AnswerSheet> answerSheets) {this.answerSheets = answerSheets;}

    public ExamStatus getExamStatus() {return examStatus;}
    public void setExamStatus(ExamStatus examStatus) {this.examStatus = examStatus;}
}
