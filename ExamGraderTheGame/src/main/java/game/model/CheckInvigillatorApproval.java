package game.model;

public class CheckInvigillatorApproval implements CheckListItems{
    private final Exam exam;

    public CheckInvigillatorApproval(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return exam.getCoverSheet().getInvigilatorApproval();
    }
}
