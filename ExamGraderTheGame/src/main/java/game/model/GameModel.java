package game.model;

import game.model.checkItems.CheckList;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    private final GameLevel gameLevel;
    private int currentLevelNumber;
    private int currentExamIndex;
    PlayerEvaluation playerEvaluation = new PlayerEvaluation();
    private List<EvaluationResult> evaluationResultList = new ArrayList<>();

    public GameModel(GameLevel gameLevel, int currentLevelNumber) {
        this.gameLevel = gameLevel;
        this.currentLevelNumber = currentLevelNumber;
        this.currentExamIndex = 0;
    }

    public Exam getCurrentExam() {
        return getCurrentExamTask().getExam();
    }

    public CheckList getCurrentCheckList() {
        return getCurrentExamTask().getCheckList();
    }

    private ExamTask getCurrentExamTask() {
        return gameLevel.getExamTask(currentExamIndex);
    }

    public boolean nextExam() {
        if (currentExamIndex < gameLevel.getExamTasks().size() - 1) {
            currentExamIndex++;
            return true;
        }
        return false;
    }

    public int getTotalExamCount() {
        return gameLevel.getExamTasks().size();
    }

    public int getRemainingExamsAfterCurrent() {
        return getTotalExamCount() - currentExamIndex - 1;
    }
    public boolean canSubmitCurrentExam() {
        CheckListEvaluation evaluation = new CheckListEvaluation(getCurrentCheckList());
        return evaluation.isCheckListComplete() && getPlayerStamp() != null;
    }

    public void reportExamTaskResult(){
        EvaluationResult evaluationResult = playerEvaluation.evaluate(getCurrentExamTask());
        evaluationResultList.add(evaluationResult);
    }
    public int getPlayerScore(){
        return playerEvaluation.calculateTotalPlayerScore(evaluationResultList);
    }
    public int getMaxScore(){
        return playerEvaluation.maxScore(evaluationResultList);
    }

    public StampType getPlayerStamp() {
    return getCurrentExamTask().getPlayerStamp();
    }

    public void stampCurrentExam(StampType stampType) {
        getCurrentExamTask().setPlayerStamp(stampType);
    }

    public int getCurrentLevelNumber() {
        return currentLevelNumber;
    }
}
