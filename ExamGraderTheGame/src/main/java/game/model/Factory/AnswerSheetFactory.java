package game.model.Factory;

import game.model.AnswerSheet;

import java.util.Map;


public class AnswerSheetFactory {

    public AnswerSheet createAnswerSheet(int questionNumber, int Pagenumber, Map<Integer, String> answersDict, String anonymousCode) {
            AnswerSheet answerSheet = new AnswerSheet();
            answerSheet.setQuestionNumber(questionNumber);
            answerSheet.setPageNumber(Pagenumber);
            answerSheet.setAnswer(answersDict.get(questionNumber));
            answerSheet.setAnonymousCode(anonymousCode);
            return answerSheet;
    }


}
