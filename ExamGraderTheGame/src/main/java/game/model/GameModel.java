package game.model;

import game.model.checkItems.CheckList;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    private final GameLevel gameLevel;
    private int currentExamIndex;
    private final List<Student> students;
    private final List<Question> questions;
    PlayerEvaluation playerEvaluation = new PlayerEvaluation();
    private List<EvaluationResult> evaluationResultList = new ArrayList<>();

    public GameModel(GameLevel gameLevel, List<Student> students, List<Question> questions) {
        this.gameLevel = gameLevel;
        this.students = students;
        this.currentExamIndex = 0;
        this.questions = questions;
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

    public boolean hasMoreExams() {
        return currentExamIndex < gameLevel.getExamTasks().size() - 1;
    }

    public List<Student> getStudents(){
        return students;
    }

    public List<String> getStudentAsStrings(){
        List<String> codesAndNames = new ArrayList<>();
        for(Student student : getStudents()){
            codesAndNames.add(student.getId() + "  -  " + student.getName());
        }

        return codesAndNames;
    }

    public String getQuestionsAsString() {
        StringBuilder allQuestions = new StringBuilder();
        int questionNumber = 1;
        for (Question question : questions) {
            allQuestions.append(questionNumber).append(". ").append(wrap(question.getQuestion(), 30)).append('\n')
                    .append("Answer: ").append(question.getCorrectAnswer()).append("\n\n");
            questionNumber += 1;
        }
        return allQuestions.toString();
    }

    private String wrap(String text, int width) {
        StringBuilder result = new StringBuilder();
        int lineLength = 0;

        for (String word : text.trim().split("\\s+")) { //wraps after whitespace
            if (lineLength > 0) {
                if (lineLength + 1 + word.length() > width) {
                    result.append('\n');
                    lineLength = 0;
                } else {
                    result.append(' ');
                    lineLength++;
                }
            }
            while (word.length() > width) {
                result.append(word, 0, width).append('\n');
                word = word.substring(width);
            }

            result.append(word);
            lineLength += word.length();
        }

        int lastBreak = result.lastIndexOf("\n");
        if (lastBreak != -1 && result.length() - lastBreak - 1 < 6) {
            result.setCharAt(lastBreak, ' ');   // join the short row to the one above
        }
        return result.toString();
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
        return gameLevel.getLevelNumber();
    }
}
