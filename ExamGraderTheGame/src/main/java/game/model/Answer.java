package game.model;

public class Answer {
    private final String answer;
    private final boolean isCorrect;


    public Answer(String question, boolean isCorrect) {
        this.answer = question;
        this.isCorrect = isCorrect;
    }

    public String getAnswer() {return answer;}
    public boolean getIsCorrect() {return isCorrect;}


}
