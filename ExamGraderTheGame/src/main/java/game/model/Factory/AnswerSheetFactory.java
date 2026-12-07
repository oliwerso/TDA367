package game.model.Factory;

import game.model.AnswerSheet;
import game.model.Generator.RandomGenerator;

import java.util.List;
import java.util.Map;


public class AnswerSheetFactory {

    RandomGenerator random;
    public AnswerSheet createAnswerSheet(int questionNumber, int Pagenumber, List<String> answersList, String anonymousCode) {
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setQuestionNumber(questionNumber);
            answerSheet.setPageNumber(Pagenumber);
            answerSheet.setAnswer(this.setAnswer(answersList));
            answerSheet.setAnonymousCode(anonymousCode);
            return answerSheet;
    }

    public String setAnswer(List<String> answers){
        int index = random.generateInt(0, answers.size());

        return String.valueOf(answers.get(index));
    }

}
