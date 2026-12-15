package game.model;

import game.model.checkItems.CheckList;

public class ExamTask {
    
    private final Exam exam;
    private final CheckList checkList;
    private StampType playerStamp;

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

    public StampType getPlayerStamp() {
        return playerStamp;
    }

    public void setPlayerStamp(StampType playerStamp) {
        this.playerStamp = playerStamp;
    }
}
