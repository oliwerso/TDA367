package game.model.checkItems;

import game.model.Exam;

public class CheckSheetAmount extends AbstractCheckList {

    private final Exam exam;

    public CheckSheetAmount(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check() {
        return exam.getCoverSheet().getSheetsAmount() == exam.getAnswerSheets().size();
    }

    @Override
    public String getName() {
        return "Amount of Sheets";
    }
}