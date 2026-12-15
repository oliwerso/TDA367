package game.model;

import game.model.checkItems.CheckList;

public class ExamTask {
    
    private final Exam exam;
    private final CheckList checkList;

    public ExamTask(Exam exam, CheckList checkList) {
        this.exam = exam;
        this.checkList = checkList;
    }

    public Exam getExam() {
        return exam;
    }

   public CheckList getCheckList() {
    return checkList;
}
}
