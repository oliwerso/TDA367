package game.model.Factory;

import game.model.*;
import game.model.Generator.CategoryGenerator;
import game.model.Generator.DateGenerator;
import game.model.Generator.RandomGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ExamFactory {
    Exam exam;
    protected CoverSheetFactory CSFactory;
    protected AnswerSheetListFactory ASListFactory;
    private CategoryGenerator categoryGenerator;
    private DateGenerator dateGenerator;
    private final RandomGenerator RG;

    private List<Boolean> answeredQuestion(List<Integer> allQuestions, List<Integer> selectedQuestions) {
        List<Boolean> answeredQuestions = new ArrayList<>();

        for (Integer question : allQuestions) {
            answeredQuestions.add(selectedQuestions.contains(question));
        }

        return answeredQuestions;
    }

    List<Student> students;


    public ExamFactory() {
        this.CSFactory = new CoverSheetFactory();
        this.ASListFactory = new AnswerSheetListFactory();
        RG = new RandomGenerator();
    }

    public Exam CreateExam(Level level, Student student, Map<Integer,String> QandADict){

        String coursecode = CategoryGenerator.Generate(level.getExamType());

        List<Integer> questions = new ArrayList<>(QandADict.keySet());
        Collections.sort(questions);

        List<Integer> selectedQuestions =
                questions.subList(0, RG.generateInt(questions.size()-2, questions.size()+1));
        List<Boolean> answeredQuestions =
                answeredQuestion(questions, selectedQuestions);
        List<AnswerSheet> answerSheets = ASListFactory.CreateAnswerSheetList(questions,QandADict, student.getId());

        CoverSheet coverSheet = CSFactory.CreateCoverSheet(level, student,
                answeredQuestions, answerSheets.size(), coursecode);


        this.exam = new Exam(coverSheet,answerSheets, level.getDate(), level.getExamType());
        return exam;
    }


}
