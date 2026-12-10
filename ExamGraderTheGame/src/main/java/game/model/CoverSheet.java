package game.model;

import java.time.LocalDate;
import java.util.List;

public class CoverSheet{
    private List<Boolean> answeredQuestions;
    private int sheetsAmount;
    private boolean invigilatorApproval;
    private boolean studentApproval;
    private String studentID;
    private LocalDate date;

    public CoverSheet(List<Boolean> answeredQuestions, int sheetsAmount, boolean invigilatorApproval,
                      boolean studentApproval, String studentID, LocalDate date) {
        this.answeredQuestions = answeredQuestions;
        this.sheetsAmount = sheetsAmount;
        this.invigilatorApproval = invigilatorApproval;
        this.studentApproval = studentApproval;
        this.studentID = studentID;
        this.date = date;
    }

    //getters
    public List<Boolean> getAnsweredQuestions() {return answeredQuestions;}
    public int getSheetsAmount() {return sheetsAmount;}
    public boolean getInvigilatorApproval() {return invigilatorApproval;}
    public boolean getStudentApproval() {return studentApproval;}
    public String getStudentID(){return studentID;}
    public LocalDate getDate() {return date;}

    //setters
    public void setAnsweredQuestions(List<Boolean> answeredQuestions) {this.answeredQuestions = answeredQuestions;}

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
