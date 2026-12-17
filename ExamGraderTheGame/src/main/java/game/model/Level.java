package game.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Level {
    private boolean isLocked;
    private Grade grade;
    private int levelNumber;
    private int time;
    private int numberOfExams;
    private Set<RandomizationType> randomizationTypes;
    private Set<RandomizationType> checkListContent;
    private LocalDate date;
    private ExamType examCategory;

    public Level(int levelNumber,boolean isLocked, ExamType examCategory, int time, int numberofExams, Set<RandomizationType> randomizationTypes,Set<RandomizationType> checkListContent) {
        this.levelNumber = levelNumber;
        this.isLocked = isLocked;
        this.time = time;
        this.numberOfExams = numberofExams;
        this.randomizationTypes = randomizationTypes;
        this.examCategory = examCategory;
        this.checkListContent = checkListContent;

    }
//getters
    public boolean getIsLocked() {return isLocked;}
    public Grade getGrade() {return grade;}
    public int getLevelNumber() {return levelNumber;}
    public int getTime() {return time;}
    public int getNumberOfExams() {
        return numberOfExams;
    }
    public Set<RandomizationType> getRandomizationTypes() {return randomizationTypes;}
    public LocalDate getDate() {return date;}
    public ExamType getExamType(){return examCategory;}
    public Set<RandomizationType> getCheckListContent(){return new HashSet<>(checkListContent);}
    //setters
    public void setTime(int time) {this.time = time;}
    public void setGrade(Grade grade) {this.grade = grade;}
    public void setLevelNumber(int levelNumber) {this.levelNumber = levelNumber;}
    public void setLocked(boolean locked) {isLocked = locked;}
    public void setNumberOfExams(int numberOfExams) {
        this.numberOfExams = numberOfExams;
    }
    public void setDate(LocalDate date) {this.date = date;}
    public void setExamType(ExamType examType) {this.examCategory = examType;}

}

