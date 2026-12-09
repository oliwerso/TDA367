

package game.model;
import game.model.Factory.ExamFactory;
import game.model.Factory.StudentFactory;
import game.model.Generator.CategoryGenerator;
import game.model.checkItems.CheckList;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LevelConfiguration {

    private final StudentFactory studentFactory;
    private final ExamFactory examFactory;

   
    public LevelConfiguration(StudentFactory studentFactory, 
                               ExamFactory examFactory) {
        this.studentFactory = studentFactory;
        this.examFactory = examFactory;
    }

   public List<Exam> configureLevel(
                
        Level level,
        Map<Integer, 
        String> questions) {

    String courseCode = CategoryGenerator.Generate(
        level.getExamType()
    );

    List<Exam> exams = new ArrayList<>();

    for (int i = 0; i < level.getNumberOfExams(); i++) {
        Student student = 
            studentFactory.createStudent(courseCode);

        Exam exam =
            examFactory.CreateExam(
                level,
                student,
                questions

            );

            exams.add(exam);
    }
    return exams;
    
    }
}
