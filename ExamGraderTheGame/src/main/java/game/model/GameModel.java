package game.model;

import game.model.checkItems.CheckList;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    private final GameLevel gameLevel;
    private int currentExamIndex;
    private final List<Student> students;
    private final List<Question> questions;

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
        return gameLevel.getExamTasks().get(currentExamIndex);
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

    public List<String> getStudentIds() {
        List<String> studentIds = new ArrayList<>();
        for (Student student : students) {
            studentIds.add(student.getId());
        }
        return studentIds;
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

    public void stampCurrentExam(StampType stampType) {
        getCurrentExamTask().setPlayerStamp(stampType);
    }
}
