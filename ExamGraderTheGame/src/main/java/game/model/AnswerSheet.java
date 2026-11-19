package game.model;

public class AnswerSheet {
    private String anonymousCode;
    private String answer;
    private int pageNumber;
    private int questionNumber;

    public AnswerSheet(String anonymousCode, String answer, int pageNumber, int questionNumber){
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
        return answer;
    }

    public void setAnswer(String answer) {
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
