

package game.model;
import game.model.Factory.ExamFactory;
import game.model.Factory.StudentFactory;
import game.model.Generator.CategoryGenerator;
import game.model.checkItems.CheckAnonymousCode;
import game.model.checkItems.CheckDate;
import game.model.checkItems.CheckInvigilatorApproval;
import game.model.checkItems.CheckList;
import game.model.checkItems.CheckSheetAmount;
import game.model.checkItems.CheckStudentApproval;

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

   public GameLevel configureLevel(        
        Level level,
        Map<Integer, 
        String> questions) {

        if (level.getDate() == null) {
            level.setDate(LocalDate.now());
        }

    String courseCode = CategoryGenerator.Generate(
        level.getExamType()
    );

    List<ExamTask> examTasks = new ArrayList<>();

    for (int i = 0; i < level.getNumberOfExams(); i++) {
        Student student = 
            studentFactory.createStudent(courseCode);

        Exam exam =
            examFactory.CreateExam(
                level,
                student,
                questions

            );

            CheckList checkList = confCheckList(level, exam);

            ExamTask examTask = new ExamTask(exam, checkList);

            examTasks.add(examTask);
    }
    return new GameLevel(level, examTasks);
    
    }

    private CheckList confCheckList(Level level, Exam exam) {

        CheckList checkList = new CheckList(exam);
        

        for (RandomizationType type : level.getRandomizationTypes()) {
            switch (type) {
                case DATE:
                    checkList.getCheckList().add(new CheckDate(exam));
                    break;
                
                case STUDENT_ID:
                    checkList.getCheckList().add(new CheckAnonymousCode());
                    break;

                case SHEETS_AMOUNT:
                    checkList.getCheckList().add(new CheckSheetAmount(exam));
                    break;

                case STUDENT_APPROVAL:
                    checkList.getCheckList().add(new CheckStudentApproval(exam));
                    break;

                case INVIGILATOR_APPROVAL:
                    checkList.getCheckList().add(new CheckInvigilatorApproval(exam));
                    break;
                
                case STUDENT_NAME:
                case ANSWERS_AMOUNT:
                        throw new UnsupportedOperationException(
                            "Missing checklinst item: " + type
                        );

            }       
        }
        return checkList;
    }
}
