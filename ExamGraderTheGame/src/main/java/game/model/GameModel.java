package game.model;

import game.model.checkItems.CheckList;

public class GameModel {

    private final GameLevel gameLevel;
    private int currentExamIndex;

    public GameModel(GameLevel gameLevel) {
        this.gameLevel = gameLevel;
        this.currentExamIndex = 0;
    }

    public Exam getCurrentExam() {
        return getCurrentExamTask().getExam();
    }

    public CheckList getCurrentCheckList() {
        return getCurrentExamTask().getCheckList();
    }

    private ExamTask getCurrentExamTask() {
        return gameLevel.getExamTasks().get(currentExamIndex);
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
    public StampType getPlayerStamp() {
    return getCurrentExamTask().getPlayerStamp();
}

    public void stampCurrentExam(StampType stampType) {
        getCurrentExamTask().setPlayerStamp(stampType);
    }
}
