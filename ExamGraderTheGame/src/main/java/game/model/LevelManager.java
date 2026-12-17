package game.model;

import java.sql.Time;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LevelManager {

    private List<Level> levels;
    private int amountOfLevels;

    public LevelManager(){
        levels = new ArrayList<>();
        amountOfLevels = 9;
        createLevels();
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
    public List<Level> getLevels(){
        return levels;
    }

    public Level getLevel(int levelNumber){
        if (levelNumber >= 1  &&  levelNumber <= amountOfLevels){  return levels.get(levelNumber -1);}
          
        throw new IllegalArgumentException("Invalid levelNumber: " + levelNumber);
    }

    public void unLockLevel(int levelNumber){
        if (0<=levelNumber && amountOfLevels > levelNumber)
            levels.get(levelNumber -1).setLocked(false);
    }
    public void reportLevelResult(int levelNumber, int playerScore, int maxScore, Time time){
       // TODO save and show player there result.

    }

   // TODO: Skapa jason fil för att spara level resultat. Subtask - läsa skriva till filer.

    private void calculateMoney(int score){
        int money = score * 100; // ??? uträckning för att få pengar vem får detta?
    }
}
