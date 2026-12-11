package game.model.checkItems;

import game.model.Exam;

public class CheckInvigilatorApproval extends AbstractCheckList {
    private final Exam exam;

    public CheckInvigilatorApproval(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return exam.getCoverSheet().getInvigilatorApproval();
    }

    @Override
    public String getName() {
        return "InvigilatorApproval";
    }
}
