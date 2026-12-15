package game.model;

public class AnswerSheet {
    private String anonymousCode;
    private Answer answer;
    private int pageNumber;
    private int questionNumber;

    public AnswerSheet(String anonymousCode, Answer answer, int pageNumber, int questionNumber, boolean isCorrect){
        this.anonymousCode = anonymousCode;
        this.answer = answer;
        this.pageNumber = pageNumber;
        this.questionNumber = questionNumber;
    }

    public String getAnonymousCode() {
        return anonymousCode;
    }

    public void setAnonymousCode(String anonymousCode) {
        this.anonymousCode = anonymousCode;
    }

    public String getAnswer() {
        return answer.getAnswer();
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public void setQuestionNumber(int questionNumber) {
        this.questionNumber = questionNumber;
    }
}
