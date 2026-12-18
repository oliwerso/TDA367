package game.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import game.model.progress.GameProgress;
import game.model.progress.LevelProgress;


public class LevelManager {

    private List<Level> levels;
    private int amountOfLevels;
    private final GameProgress gameProgress;

    public LevelManager(GameProgress gameProgress){
        this.gameProgress = gameProgress;
        levels = new ArrayList<>();
        amountOfLevels = 9;
        createLevels();
        applySavedProgress();
    }

    private void createLevels(){
        levels.add(new Level(1,false, ExamType.MATH,13, 4, Set.of(RandomizationType.SHEETS_AMOUNT,RandomizationType.INVIGILATOR_APPROVAL),Set.of(RandomizationType.SHEETS_AMOUNT,RandomizationType.INVIGILATOR_APPROVAL)));
        levels.add(new Level(2,true, ExamType.PROGRAMMING,13,4, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL)));
        levels.add(new Level(3,true, ExamType.MATH,13,4, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL)));
        levels.add(new Level(4,true, ExamType.PROGRAMMING,13,7, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));
        levels.add(new Level(5,true, ExamType.MATH,13,7, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));
        levels.add(new Level(6,true, ExamType.PROGRAMMING,13,7, Set.of(),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));
        levels.add(new Level(7,true, ExamType.MATH,13,10, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));
        levels.add(new Level(8,true, ExamType.PROGRAMMING,13,10, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));
        levels.add(new Level(9,true, ExamType.MATH,13,10, Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT),Set.of(RandomizationType.STUDENT_ID,RandomizationType.SHEETS_AMOUNT,RandomizationType.STUDENT_APPROVAL,RandomizationType.INVIGILATOR_APPROVAL,RandomizationType.ANSWERS_AMOUNT)));

    }
    public List<Level> getLevels(){
        return levels;
    }

    public Level getLevel(int levelNumber){
        if (levelNumber >= 1  &&  levelNumber <= amountOfLevels){  return levels.get(levelNumber -1);}
          
        throw new IllegalArgumentException("Invalid levelNumber: " + levelNumber);
    }

    public void unLockLevel(int levelNumber){
        if (1 <= levelNumber && amountOfLevels >= levelNumber)
            levels.get(levelNumber -1).setLocked(false);
    }
    
    public void updateLevelResult(int levelNumber, int playerScore, int maxScore, long time){
        Grade grade = calculateGrade(playerScore, maxScore);
        Level level = getLevel(levelNumber);

        LevelProgress levelProgress = gameProgress.getLevelProgress(levelNumber);
        levelProgress.addResult(calculatePoints(playerScore, maxScore), time);
        levelProgress.updateGrade(grade);
        level.setGrade(levelProgress.getBestGrade());

        updateMoney(grade);

        if (grade.getValue() >= 3 && levelNumber < amountOfLevels){
            unLockLevel(levelNumber + 1);
        }
    }

    public void updateMoney(Grade grade){
        int money = calculateMoney(grade);
        gameProgress.setMoney(gameProgress.getMoney() + money);
    }

    private int calculateMoney(Grade grade){
        return grade.getValue() * 100;
    }

    private double calculatePoints(int playerScore, int maxScore){
        return ((double) playerScore /maxScore) * 100;
    }

    private Grade calculateGrade(int playerScore, int maxScore){
        double gradePercent = calculatePoints(playerScore, maxScore);
        if (gradePercent < 60) {
            return Grade.GRADE_U;
        }
        else if (gradePercent <= 70) {
            return Grade.GRADE_3;
        }
        else if (gradePercent <= 90) {
            return Grade.GRADE_4;
        }
        else {
            return Grade.GRADE_5;
        }
    }

    private void applySavedProgress() {
        for (int i = 1; i <= amountOfLevels; i++) {
            Level level = getLevel(i);
            LevelProgress progress = gameProgress.getLevelProgress(i);
            level.setGrade(progress.getBestGrade());

            if (progress.getBestGrade().getValue() >= 3 && i < amountOfLevels) {
                getLevel(i + 1).setLocked(false);
            }
        }
    }

    public GameProgress getGameProgress(){
        return gameProgress;
    }
}
