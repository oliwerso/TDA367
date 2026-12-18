package game.model;

import java.util.List;
import java.util.Set;

public class GameLevel {

    private final Level level;
    private final List<ExamTask> examTasks;


    public  GameLevel(Level level, List<ExamTask> examTasks) {
        this.level = level;
        this.examTasks = List.copyOf(examTasks);
    }
    
    public int getLevelNumber(){
        return level.getLevelNumber();
    }

    public List<ExamTask> getExamTasks() {
        return examTasks;
    }

    public ExamTask getExamTask(int index){return examTasks.get(index);}

    public Set<RandomizationType> getCheckListContent() {
        return level.getCheckListContent();
    }
}