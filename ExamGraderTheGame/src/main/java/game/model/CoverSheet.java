package game.model;

import java.time.LocalDate;

public class CoverSheet{
    private int answersAmount;
    private int sheetsAmount;
    private boolean invigilatorApproval;
    private boolean studentApproval;
    private String studentID;
    private LocalDate date;


    //getters
    public int getAnswersAmount() {return answersAmount;}
    public int getSheetsAmount() {return sheetsAmount;}
    public boolean getInvigilatorApproval() {return invigilatorApproval;}
    public boolean getStudentApproval() {return studentApproval;}
    public String getStudentID(){return studentID;}
    public LocalDate getDate() {return date;}

    //setters
    public void setAnswersAmount(int answersAmount) {
        this.answersAmount = answersAmount;
    }
    public void setSheetsAmount(int sheetsAmount) {
         this.sheetsAmount = sheetsAmount;
    }
    public void setInvigilatorApproval(boolean invigilatorApproval) {
        this.invigilatorApproval = invigilatorApproval;
    }

    public void setStudentApproval(boolean studentApproval){
        this.studentApproval = studentApproval;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setDate(LocalDate date) {this.date = date;}

}
