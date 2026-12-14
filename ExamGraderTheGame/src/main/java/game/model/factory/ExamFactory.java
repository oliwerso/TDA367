package game.model.factory;

import game.model.*;
import game.model.generator.CategoryGenerator;
import game.model.generator.ExamStatusGenerator;
import game.model.generator.RandomGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ExamFactory {
    Exam exam;
    protected CoverSheetFactory CsFactory;
    protected AnswerSheetListFactory AsListFactory;
    private final RandomGenerator Rg;
    private final ExamStatusGenerator examStatusGenerator = new ExamStatusGenerator();;

    List<Student> students;


    public ExamFactory() {
        this.CsFactory = new CoverSheetFactory();
        this.AsListFactory = new AnswerSheetListFactory();

        Rg = new RandomGenerator();
    }

    public Exam createExam(Level level, Student student, List<Question> questions){

        String courseCode = CategoryGenerator.generate(level.getExamType());


        List<Question> selectedQuestions =
                questions.subList(0, Rg.generateInt(questions.size()-3, questions.size()-1));


        List<Boolean> answeredQuestions = createAnsweredQuestion(selectedQuestions, selectedQuestions);

        List<AnswerSheet> answerSheets = AsListFactory.createAnswerSheetList(questions, student.getId());

        CoverSheet coverSheet = CsFactory.createCoverSheet(level, student,
                answeredQuestions, answerSheets.size(), courseCode);

        ExamStatus status = examStatusGenerator.generate(answerSheets);

        this.exam = new Exam(coverSheet,answerSheets, status, level.getExamType());


        return exam;
    }



    private List<Boolean> createAnsweredQuestion(List<Question> allQuestions, List<Question> selectedQuestions) {
        List<Boolean> answeredQuestions = new ArrayList<>();

        for (Question q : allQuestions) {
            answeredQuestions.add(selectedQuestions.contains(q));
        }

        return answeredQuestions;
    }


}
