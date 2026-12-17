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
        // skapa ett skal för de nio levlar som ska finnas.
        Set<RandomizationType> checkListContent = new HashSet<>();
        checkListContent.add(RandomizationType.DATE);
        checkListContent.add(RandomizationType.INVIGILATOR_APPROVAL);
        checkListContent.add(RandomizationType.STUDENT_APPROVAL);

        levels.add(new Level(1,false, ExamType.MATH,13, 4, Set.of(),checkListContent)); // Exempel
        levels.add(new Level(2,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(3,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(4,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(5,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(6,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(7,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(8,true, ExamType.MATH,13,10, Set.of(),checkListContent));
        levels.add(new Level(9,true, ExamType.MATH,13,10, Set.of(),checkListContent));

    }

    public Level getLevel(int levelNumber){
        if (levelNumber >= 1  &&  levelNumber <= amountOfLevels){  return levels.get(levelNumber -1);}
          
        throw new IllegalArgumentException("Invalid levelNumber: " + levelNumber);
    }

    public void unLockLevel(int levelNumber){
        if (1 <= levelNumber && amountOfLevels >= levelNumber)
            levels.get(levelNumber -1).setLocked(false);
    }
    public void updateLevelResult(int levelNumber, int playerScore, int maxScore, int time){
       // updates the levels' results.
        Grade grade = calculateLevelResult(playerScore, maxScore, time, levelNumber);
        Level level = getLevel(levelNumber);

        LevelProgress levelProgress = gameProgress.getLevelProgress(levelNumber);
        levelProgress.addResult(playerScore, time);
        levelProgress.updateGrade(grade);
        level.setGrade(levelProgress.getBestGrade());

        if (grade.getValue() >= 3 && levelNumber < amountOfLevels){
            unLockLevel(levelNumber + 1);
        }
    }

    public void updateMoney(int score){
        int money = calculateMoney(score);
        gameProgress.setMoney(gameProgress.getMoney() + money);
    }

   // TODO: Skapa jason fil för att spara level resultat. Subtask - läsa skriva till filer.

    private int calculateMoney(int score){
        int money = score * 100; // ??? uträckning för att få pengar vem får detta?
        return money;
    }

    private Grade calculateLevelResult(int points, int maxscore, int time, int levelNumber){
        // TODO: Specifisera hur gränser för level resultat/ betyg/ stjärnor.
        return Grade.GRADE_3;
    }

    private void applySavedProgress() {
        for (int i = 1; i <= amountOfLevels; i++) {
            Level level = getLevel(i);
            LevelProgress progress = gameProgress.getLevelProgress(i);
            level.setGrade(progress.getBestGrade());

            if (progress.getBestGrade() != Grade.GRADE_U && i < amountOfLevels) {
                getLevel(i + 1).setLocked(false);
            }
        }
    }
}
