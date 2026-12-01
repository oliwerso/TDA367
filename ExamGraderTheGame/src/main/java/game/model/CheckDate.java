package game.model;

public class CheckDate implements CheckListItems{
    private final Exam exam;

    public CheckDate(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        return true ;//exam.getDate().equals(exam.getCoverSheet().getDate());
    }
}
