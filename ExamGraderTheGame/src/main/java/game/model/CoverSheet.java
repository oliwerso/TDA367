package game.model;

public class CoverSheet{
    private int answersAmount;
    private int sheetsAmount;
    private boolean invigillatorApproval;
    private boolean studentApproval;
    private String studentID;
    private String date;

    public CoverSheet(){

    }

    //getters
    public int getAnswersAmount() {return answersAmount;}
    public int getSheetsAmount() {return sheetsAmount;}
    public boolean getInvigillatorApproval() {return invigillatorApproval;}
    public boolean getStudentApproval() {return studentApproval;}
    public String getStudentID(String studentID){return studentID;}
    public String getDate() {return date;}
    //setters
    protected void setAnswersAmount(int answersAmount) {
        this.answersAmount = answersAmount;
    }
    protected void setSheetsAmount(int sheetsAmount) {
         this.sheetsAmount = sheetsAmount;
    }
    protected void setInvigillatorApproval(boolean invigillatorApproval) {
        this.invigillatorApproval = invigillatorApproval;
    }

    protected void setStudentApproval(boolean studentApproval){
        this.studentApproval = studentApproval;
    }

    protected void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    protected void setDate(String date) {this.date = date;}

}
