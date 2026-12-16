package game.model;

import java.util.List;

public class Question {
    private String question;
    private String correctAnswer;
    private List<String> possibleAnswers;
    private List<CalculationPart> calculationParts;

    public List<CalculationPart> getCalculationParts() {
        return calculationParts;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<String> getPossibleAnswers() {
        return possibleAnswers;
    }

    public void setPossibleAnswers(List<String> possibleAnswers) {
        this.possibleAnswers = possibleAnswers;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public void setCalculationParts(List<CalculationPart> calculationParts) {
        this.calculationParts = calculationParts;
    }
}



