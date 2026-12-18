package game.model;

import game.model.checkItems.AbstractCheckList;
import game.model.checkItems.CheckList;


public class CheckListEvaluation {
    private final CheckList checklist;

    public CheckListEvaluation(CheckList checklist) {
        this.checklist = checklist;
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
    public int amountOfChecks(){
        return checklist.getCheckList().size() +1;
    }

}
