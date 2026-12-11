package game.model.factory;

import game.model.AnswerSheet;
import game.model.generator.RandomGenerator;

import java.util.List;


public class AnswerSheetFactory {

    RandomGenerator Random;
    public AnswerSheet createAnswerSheet(int questionNumber, int pagenumber, List<String> answersList, String anonymousCode) {
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setQuestionNumber(questionNumber);
            answerSheet.setPageNumber(pagenumber);
            answerSheet.setAnswer(this.setAnswer(answersList));
            answerSheet.setAnonymousCode(anonymousCode);
            return answerSheet;
    }


    public String setAnswer(List<String> answers){
        int index = Random.generateInt(0, answers.size());

        return String.valueOf(answers.get(index));
    }

}
