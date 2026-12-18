

package game.model;
import game.model.factory.ExamFactory;
import game.model.factory.StudentFactory;
import game.model.generator.CategoryGenerator;
import game.model.checkItems.CheckAnonymousCode;
import game.model.checkItems.CheckDate;
import game.model.checkItems.CheckInvigilatorApproval;
import game.model.checkItems.CheckList;
import game.model.checkItems.CheckSheetAmount;
import game.model.checkItems.CheckStudentApproval;
import game.service.ReadJSON;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.util.*;
import java.time.LocalDate;

import game.model.generator.AnswerGenerator;
import game.model.factory.StudentFactory;
import game.model.factory.ExamFactory;

public class LevelConfiguration {

    private final StudentFactory studentFactory;
    private final ExamFactory examFactory;
    private List<Question> questions;
   
    public LevelConfiguration(StudentFactory studentFactory, ExamFactory examFactory) {
        this.studentFactory = studentFactory;
        this.examFactory = examFactory;
    }

    private List<Question> createQuestions(){
        AnswerGenerator questionGenerator =
                new AnswerGenerator("game/questions.json");

        questions = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            questions.add(
                    questionGenerator.getRandomQuestion()
            );
        }

        return questions;
    }

    public GameLevel configureLevel(Level level) {

        if (level.getDate() == null) {
            level.setDate(LocalDate.now());
        }

        List<Question> questions = createQuestions();

   String courseCode = CategoryGenerator.generate(level.getExamType());
    List<ExamTask> examTasks = new ArrayList<>();

    for (int i = 0; i < level.getNumberOfExams(); i++) {
        Student student = studentFactory.createStudent(courseCode);

        Exam exam = examFactory.createExam(level, student, questions);

            CheckList checkList = configCheckList(level.getCheckListContent(), exam, student);

            ExamTask examTask = new ExamTask(exam, checkList);

            examTasks.add(examTask);
    }
    return new GameLevel(level, examTasks);
    
    }

    private CheckList configCheckList(Set<RandomizationType> checkListContent, Exam exam, Student student) {

        CheckList checkList = new CheckList(exam);
        

        for (RandomizationType type : checkListContent) {
            switch (type) {
                case DATE:
                    checkList.getCheckList().add(new CheckDate(exam));
                    break;
                
                case STUDENT_ID:
                    checkList.getCheckList().add(new CheckAnonymousCode(exam, student.getId()));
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

    public List<Student> generateStudentsForComputer(GameLevel gameLevel){
        Set<Student> studentSet = new HashSet<>();
        for(ExamTask task: gameLevel.getExamTasks()){
            Student student = task.getExam().getCoverSheet().getStudent();
            studentSet.add(student);
        }
        for (int i = 0; i<25; i++){
           String examCategory = CategoryGenerator.generate(ExamType.MATH);
           String examCategory1 = CategoryGenerator.generate(ExamType.PROGRAMMING);
           Student student1 =  studentFactory.createStudent(examCategory);
           Student student2 = studentFactory.createStudent(examCategory1);
           studentSet.add(student1);
           studentSet.add(student2);
        }
        List<Student> students = new ArrayList<>(studentSet);
        Collections.shuffle(students);

        return students;
    }

    public List<Question> getQuestions(){
        return questions;
    }

}
