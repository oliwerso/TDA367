package game.model.checkItems;

import game.model.Exam;

public class CheckDate extends AbstractCheckList {
    private final Exam exam;

    public CheckDate(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return true ;//exam.getDate().equals(exam.getCoverSheet().getDate());
    }

    @Override
    public String getName() {
        return "Date";
    }
}
