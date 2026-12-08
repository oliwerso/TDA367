package game.model;

public class Student {

    private String name;
    private String id;
    private boolean Approval;
    public Student(String name, String id){
        this.name = name;
        this.id = id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name){
        this.name= name;
    }
    public String getName(){
        return name;
    }
    public String getId(){
        return id;
    }

    public boolean getApproval(){ return Approval;}
    public void setApproval(boolean approval){
        Approval = approval;
    }
}
