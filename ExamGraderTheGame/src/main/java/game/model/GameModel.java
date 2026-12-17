package game.model;

import game.model.checkItems.CheckList;

import java.util.List;

public class GameModel {

        private final GameLevel gameLevel;
        private int currentExamIndex;
        private final List<Student> students;

        public GameModel(GameLevel gameLevel, List<Student> students) {
            this.gameLevel = gameLevel;
            this.students = students;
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

        public List<Student> getStudents(){
            return students;
        }
}
