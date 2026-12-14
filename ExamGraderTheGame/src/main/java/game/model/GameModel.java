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

        public void nextExam() {
            if (currentExamIndex < gameLevel.getExamTasks().size() - 1) {
                currentExamIndex++;
            }
        }

        public boolean hasMoreExams() {
            return currentExamIndex < gameLevel.getExamTasks().size() - 1;
        }
}
