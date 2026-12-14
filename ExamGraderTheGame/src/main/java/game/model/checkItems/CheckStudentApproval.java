package game.model.checkItems;

import game.model.Exam;

public class CheckStudentApproval extends AbstractCheckList {
    private final Exam exam;

    public CheckStudentApproval(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return exam.getCoverSheet().getStudentApproval();
    }

    @Override
    public String getName() {
        return "Student approval";
    }
}
