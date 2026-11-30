package game.model;

public class Level {
    private boolean isLocked;
    private int stars = 0;
    private int levelNumber;
    private ExamType examCategory;
    private int time;
    private int numberOfExams;

    public Level(int levelNumber,boolean isLocked, ExamType examCategory, int time, int numberofExams){
        this.levelNumber = levelNumber;
        this.isLocked = isLocked;
        this.examCategory = examCategory;
        this.time = time;
        this.numberOfExams = numberofExams;

    }
//getters
    public boolean getIsLocked() {return isLocked;}
    public int getStars() {return stars;}
    public int getLevelNumber() {return levelNumber;}
    public ExamType setExamCategory() {return examCategory;}
    public int getTime() {return time;}
    public int getNumberOfExams() {
        return numberOfExams;
    }

    //setters
    public void setExamCategory(ExamType examCategory) {this.examCategory = examCategory;}
    public void setTime(int time) {this.time = time;}
    public void setStars(int stars) {this.stars = stars;}
    public void setLevelNumber(int levelNumber) {this.levelNumber = levelNumber;}
    public void setLocked(boolean locked) {isLocked = locked;}
    public void setNumberOfExams(int numberOfExams) {
        this.numberOfExams = numberOfExams;
    }
}

