package game.model.checkItems;

import game.model.AnswerSheet;
import game.model.Exam;

import java.util.List;

public class CheckQuestionNumbers extends AbstractCheckList {
    private final Exam exam;

    public CheckQuestionNumbers(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check() {
        List<AnswerSheet> answersSheets = exam.getAnswerSheets();

        for (int i = 0; i < answersSheets.size(); i++) {
            if(answersSheets.get(i).getQuestionNumber() != i + 1){
                return false;
            }
        }
        return true;
    }

    @Override
    public String getName() {
        return "Question numbers";
    }
}
