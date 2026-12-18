package game.model;

import java.time.LocalDate;
import java.util.List;

public class CoverSheet{
    private List<Boolean> answeredQuestions;
    private int sheetsAmount;
    private boolean invigilatorApproval;
    private boolean studentApproval;
    private Student student;
    private LocalDate date;

    public CoverSheet(List<Boolean> answeredQuestions, int sheetsAmount, boolean invigilatorApproval, boolean studentApproval, Student student ,LocalDate date) {
        this.answeredQuestions = answeredQuestions;
        this.sheetsAmount = sheetsAmount;
        this.invigilatorApproval = invigilatorApproval;
        this.studentApproval = studentApproval;
        this.student = student;
        this.date = date;
    }

    //getters
    public List<Boolean> getAnsweredQuestions() {return answeredQuestions;}
    public int getSheetsAmount() {return sheetsAmount;}
    public boolean getInvigilatorApproval() {return invigilatorApproval;}
    public boolean getStudentApproval() {return studentApproval;}
    public String getStudentName(){return student.getName();}
    public String getStudentID(){return student.getId();}
    public LocalDate getDate() {return date;}
    public Student getStudent(){return student;}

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

    public void setDate(LocalDate date) {this.date = date;}

}
