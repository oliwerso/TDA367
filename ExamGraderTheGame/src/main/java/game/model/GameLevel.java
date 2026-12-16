package game.model;

import java.util.List;

public class GameLevel {

    private final Level level;
    private final List<ExamTask> examTasks;


    public  GameLevel(Level level, List<ExamTask> examTasks) {
        this.level = level;
        this.examTasks = List.copyOf(examTasks);
    }
    
    public Level getLevel() {
        return  level;
    }

    public List<ExamTask> getExamTasks() {
        return examTasks;
    }

    public ExamTask getExamTask(int index){return examTasks.get(index);}

   
}