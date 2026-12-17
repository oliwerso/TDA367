package game.model.checkItems;

import game.model.AnswerSheet;
import game.model.Exam;


public class CheckAnonymousCode extends AbstractCheckList {
    private final Exam exam;
    private final String studentID;

    public CheckAnonymousCode(Exam exam, String studentID) {
        this.exam = exam;
        this.studentID = studentID;
    }

    @Override
    public boolean check() {
        for (AnswerSheet sheet : exam.getAnswerSheets()) {
            if (!studentID.equals(sheet.getAnonymousCode())){
                return false;
            }
        }
        return true;
    }

    @Override
    public String getName() {
        return "Anonymous code";
    }
}
