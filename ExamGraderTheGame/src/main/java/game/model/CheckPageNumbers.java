package game.model;

import java.util.List;

public class CheckPageNumbers implements CheckListItems{
    private final Exam exam;

    public CheckPageNumbers(Exam exam) {
        this.exam = exam;
    }

    @Override
    public boolean check(){
        List<AnswerSheet> answersSheets = exam.getAnswerSheets();
        for (int i=0; i< answersSheets.size(); i++){
            if (answersSheets.get(i).getPageNumber() != i + 1){
                return false;
            }
        }
        return true;
    }
}
