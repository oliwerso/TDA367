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

    private List<Boolean> answeredQuestion(List<Integer> allQuestions, List<Integer> selectedQuestions) {
        List<Boolean> answeredQuestions = new ArrayList<>();

        for (Integer question : allQuestions) {
            answeredQuestions.add(selectedQuestions.contains(question));
        }

        return answeredQuestions;
    }

    List<Student> students;


    public ExamFactory() {
        this.CsFactory = new CoverSheetFactory();
        this.AsListFactory = new AnswerSheetListFactory();
        Rg = new RandomGenerator();
    }

    public Exam createExam(Level level, Student student, Map<Integer,List<String>> qAndADict){

        String courseCode = CategoryGenerator.generate(level.getExamType());

        List<Integer> questions = new ArrayList<>(qAndADict.keySet());
        Collections.sort(questions);

        List<Integer> selectedQuestions =
                questions.subList(0, Rg.generateInt(questions.size()-2, questions.size()+1));


        List<Boolean> answeredQuestions = answeredQuestion(questions, selectedQuestions);

        List<AnswerSheet> answerSheets = AsListFactory.createAnswerSheetList(questions, student.getId());

        CoverSheet coverSheet = CsFactory.createCoverSheet(level, student,
                answeredQuestions, answerSheets.size(), courseCode);


        this.exam = new Exam(coverSheet,answerSheets, level.getDate(), level.getExamType());

        this.exam.setExamStatus(ExamStatusGenerator.generate());
        return exam;
    }


}
