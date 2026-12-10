package game.model;

import game.model.checkItems.AbstractCheckList;
import game.model.checkItems.CheckList;


public class PlayerEvaluation {
    private final CheckList checklist;
    private final Exam exam;

    public PlayerEvaluation(CheckList checklist, Exam exam) {
        this.checklist = checklist;
        this.exam = exam;
    }

    public boolean isCheckListComplete(){
        for (AbstractCheckList item : checklist.getCheckList()){
            if (item.getPlayerAnswer() == PlayerAnswer.NOT_CHECKED){
                return false;
            }
        }
        return true;
    }

    public int amountOfCorrectChecks(){
        int correctChecks = 0;

        for (AbstractCheckList item : checklist.getCheckList()) {
            boolean actualAnswer = item.check();
            boolean playerAnswerGreen = item.getPlayerAnswer() == PlayerAnswer.GREEN;

            if (actualAnswer == playerAnswerGreen) {
                correctChecks++;
            }
        }
        return correctChecks;
    }

    public boolean correctStampedExam(){
        //TODO kolla mot gamemodel examStamp Status så att de stämmer
        //return exam.getExamStatus().equals(gamemodel.getexamStamp());
        return true; 
    }

}
