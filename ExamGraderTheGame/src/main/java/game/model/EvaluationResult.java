package game.model;

public class EvaluationResult {
    private final boolean correctStamp;
    private final int correctChecklistAnswers;
    private final int totalChecklistAnswers;

    public EvaluationResult(boolean correctStamp, int correctChecklistAnswers, int totalChecklistAnswers) {
        this.correctStamp = correctStamp;
        this.correctChecklistAnswers = correctChecklistAnswers;
        this.totalChecklistAnswers = totalChecklistAnswers;
    }

    public boolean isCorrectStamp() {
        return correctStamp;
    }

    public int getCorrectChecklistAnswers() {
        return correctChecklistAnswers;
    }

    public int getTotalChecklistAnswers() {
        return totalChecklistAnswers;
    }
}
