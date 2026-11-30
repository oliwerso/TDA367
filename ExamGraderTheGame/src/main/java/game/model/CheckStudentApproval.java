package game.model;

public class CheckStudentApproval implements CheckListItems{
    private final Exam exam;

    public CheckStudentApproval(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return exam.getCoverSheet().getStudentApproval();
    }
}
