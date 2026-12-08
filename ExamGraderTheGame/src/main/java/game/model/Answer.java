package game.model;

public class Answer {
    private final String question;
    private final boolean isCorrect;


    public Answer(String question, boolean isCorrect) {
        this.question = question;
        this.isCorrect = isCorrect;
    }

    public String getQuestion() {return question;}
    public boolean getIsCorrect() {return isCorrect;}


}
