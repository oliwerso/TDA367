

public class CoverSheet{
    private int AnswersAmount;
    private int SheetsAmount;
    private boolean InvigillatorApproval;
    private boolean StudentApproval;
    private String StudentID;
    private int Date;

    public coversheet(){

    }

    //getters
    public int getAnswersAmount() {return AnswersAmount;}
    public int getSheetsAmount() {return SheetsAmount;}
    public boolean getInvigillatorApproval() {return InvigillatorApproval;}
    public boolean getStudentApproval() {return StudentApproval;}
    public string getStudentID(string studentID){return studentID;}
    public int getDate() {return Date;}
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

    protected int setStudentID(string studentID) {
        StudentID = studentID;
    }

    protected int setDate(string date) {Date = date;}

}
