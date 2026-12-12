package game.model.factory;

import game.model.Answer;
import game.model.AnswerSheet;
import game.model.Question;
import game.model.generator.AnswerGenerator;
import game.model.generator.RandomGenerator;

import java.util.List;


public class AnswerSheetFactory {
    AnswerGenerator answerGenerator = new AnswerGenerator();

    public AnswerSheet createAnswerSheet(int questionNumber, Question question, int pagenumber, String anonymousCode) {
        Answer answer = getAnswer(question);
        return new AnswerSheet(anonymousCode,answer,pagenumber,questionNumber,answer.getIsCorrect());
    }


    public Answer getAnswer(Question question){
        return answerGenerator.createAnswer(question);
    }

}
