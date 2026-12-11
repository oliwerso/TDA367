package game.model.factory;

import game.model.AnswerSheet;
import game.model.generator.RandomGenerator;

import java.util.List;


public class AnswerSheetFactory {

    RandomGenerator random;
    public AnswerSheet createAnswerSheet(int questionNumber, int pagenumber, List<String> answersList, String anonymousCode) {
        this.random = new RandomGenerator();
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setQuestionNumber(questionNumber);
            answerSheet.setPageNumber(pagenumber);
            answerSheet.setAnswer(this.setAnswer(answersList));
            answerSheet.setAnonymousCode(anonymousCode);
            return answerSheet;
    }

    public String setAnswer(List<String> answers){
        int index = random.generateInt(0, answers.size()-1);

        return String.valueOf(answers.get(index));
    }

}
