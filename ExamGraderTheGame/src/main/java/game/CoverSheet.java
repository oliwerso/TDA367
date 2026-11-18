

public class CoverSheet{
    private int AnswersAmount;
    private int SheetsAmount;
    private boolean InvigillatorApproval;
    private boolean StudentApproval;
    private String StudentID;
    private String Date;

    public CoverSheet(){

    }

    //getters
    public int getAnswersAmount() {return AnswersAmount;}
    public int getSheetsAmount() {return SheetsAmount;}
    public boolean getInvigillatorApproval() {return InvigillatorApproval;}
    public boolean getStudentApproval() {return StudentApproval;}
    public String getStudentID(String studentID){return studentID;}
    public String getDate() {return Date;}
    //setters
    protected int setAnswersAmount(int answersAmount) {
        AnswersAmount = answersAmount;
    }
    protected int setSheetsAmount(int sheetsAmount) {
        SheetsAmount = sheetsAmount;
    }
    protected int setInvigillatorApproval(boolean invigillatorApproval) {
        InvigillatorApproval = invigillatorApproval;
    }

    protected int setStudentApproval(boolean studentApproval){
        StudentApproval = studentApproval;
    }

    protected int setStudentID(String studentID) {
        StudentID = studentID;
    }

    protected int setDate(String date) {Date = date;}

}
