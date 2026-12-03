package game.model;

public class CheckSheetAmount implements CheckListItems {

    private final Exam exam;

    public CheckSheetAmount(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check() {
        return exam.getCoverSheet().getSheetsAmount() == exam.getAnswerSheets().size();
    }
}