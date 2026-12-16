package game.model.factory;

import game.model.*;
import game.model.generator.CategoryGenerator;
import game.model.generator.ExamStatusGenerator;
import game.model.generator.RandomGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        List<Question> selectedQuestions = createSelectedQuestions(questions);
        List<Boolean> answeredQuestions = createAnsweredQuestion(selectedQuestions);

        List<AnswerSheet> answerSheets = AsListFactory.createAnswerSheetList(selectedQuestions, student.getId());
        CoverSheet coverSheet = CsFactory.createCoverSheet(level, student,
                answeredQuestions, answerSheets.size(), courseCode);

        ExamStatus status = examStatusGenerator.generate(answerSheets);

        this.exam = new Exam(coverSheet,answerSheets, status, level.getExamType());
        return exam;
    }


    private List<Question> createSelectedQuestions(List<Question> questions){
        int amount = Rg.generateInt(questions.size()-2, questions.size()-2);

        List<Question> selectedQuestions = new ArrayList<>(Collections.nCopies(questions.size(), null));

        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            indexes.add(i);
        }

        Collections.shuffle(indexes);

        for (int i = 0; i < amount; i++) {
            int questionIndex = indexes.get(i);
            selectedQuestions.set(questionIndex, questions.get(questionIndex));
        }

        selectedQuestions = new ArrayList<>(selectedQuestions.subList(0, amount));
        return selectedQuestions;
    }

    private List<Boolean> createAnsweredQuestion(List<Question> examQuestions) {

        List<Boolean> answeredQuestions = new ArrayList<>();

        for (Question question : examQuestions) {
            answeredQuestions.add(question != null);
        }

        return answeredQuestions;
    }


}
