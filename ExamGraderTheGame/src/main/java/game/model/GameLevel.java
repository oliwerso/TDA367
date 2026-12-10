package game.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import game.model.Generator.CategoryGenerator;
import game.model.checkItems.CheckList;
import impl.org.controlsfx.collections.MappingChange.Map;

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

    public List<ExamTask> gExamTasks() {
        return examTasks;
    }

   
}