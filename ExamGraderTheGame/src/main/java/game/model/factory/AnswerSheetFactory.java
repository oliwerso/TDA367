package game.model.factory;

import game.model.AnswerSheet;
import game.model.Question;
import game.model.generator.AnswerGenerator;
import game.model.generator.RandomGenerator;

import java.util.List;


public class AnswerSheetFactory {
    AnswerGenerator answerGenerator = new AnswerGenerator();

    public AnswerSheet createAnswerSheet(Question question, int pagenumber, List<String> answersList, String anonymousCode) {
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setQuestionNumber(question.get);
            answerSheet.setPageNumber(pagenumber);
            answerSheet.setAnswer(this.setAnswer(answersList));
            answerSheet.setAnonymousCode(anonymousCode);
            return answerSheet;
    }


    public String setAnswer(Question question){
        answerGenerator.createAnswer()
    }

}
