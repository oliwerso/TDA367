package game.model;

import java.time.LocalDate;

public class CoverSheet{
    private int answersAmount;
    private int sheetsAmount;
    private boolean invigilatorApproval;
    private boolean studentApproval;
    private String studentID;
    private LocalDate date;

    public CoverSheet(int answersAmount, int sheetsAmount, boolean invigilatorApproval, boolean studentApproval, String studentID /*,LocalDate date*/) {
        this.answersAmount = answersAmount;
        this.sheetsAmount = sheetsAmount;
        this.invigilatorApproval = invigilatorApproval;
        this.studentApproval = studentApproval;
        this.studentID = studentID;
        //this.date = date;
    }

    //getters
    public int getAnswersAmount() {return answersAmount;}
    public int getSheetsAmount() {return sheetsAmount;}
    public boolean getInvigilatorApproval() {return invigilatorApproval;}
    public boolean getStudentApproval() {return studentApproval;}
    public String getStudentID(){return studentID;}
    public LocalDate getDate() {return date;}

    //setters
    protected void setAnswersAmount(int answersAmount) {
        this.answersAmount = answersAmount;
    }
    protected void setSheetsAmount(int sheetsAmount) {
         this.sheetsAmount = sheetsAmount;
    }
    protected void setInvigilatorApproval(boolean invigilatorApproval) {
        this.invigilatorApproval = invigilatorApproval;
    }

    protected void setStudentApproval(boolean studentApproval){
        this.studentApproval = studentApproval;
    }

    protected void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    protected void setDate(LocalDate date) {this.date = date;}

}
