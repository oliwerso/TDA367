package game.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.databind.jsonschema.SchemaAware;
import game.model.factory.StudentFactory;
import game.model.factory.ExamFactory;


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

        levels.add(new Level(1,false, ExamType.MATH,13, 10, Set.of(),checkListContent)); // Exempel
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
        if (0<=levelNumber && amountOfLevels > levelNumber)
            levels.get(levelNumber -1).setLocked(false);
    }

   // TODO: Skapa jason fil för att spara level resultat. Subtask - läsa skriva till filer.

    public int getLevelResult(int points, int time, int levelNumber){
        // Räknar ut resultatet och kollar om det är nytt person bästa.
        int result = calculateLevelResult(points, time, levelNumber);
        if (result> levels.get(levelNumber -1).getStars()){
            levels.get(levelNumber -1).setStars(result);
        }
        return result;
    }

    private int calculateLevelResult(int points, int time, int levelNumber){
        // TODO: Specifisera hur gränser för level resultat/ betyg/ stjärnor.
        return 3;
    }

    public void tryStartLevel(int levelNumber){
        System.out.println("Försöker starta level: " + levelNumber);

        if (!levels.get(levelNumber - 1).getIsLocked()) {
            createGameLevel(levelNumber);
        } else {
            System.out.println("Level " + levelNumber + " är låst!");
        }
    }

    public  GameLevel createGameLevel(int levelNumber){
      
        Level level = getLevel(levelNumber);

        if (level.getIsLocked()) {
            throw new IllegalStateException("Level is locked");
        }
        LevelConfiguration configuration = new LevelConfiguration(new StudentFactory(), new ExamFactory()
    );
        
        return configuration.configureLevel(level);
}
}
