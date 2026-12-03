package game.model.Factory;

import game.model.AnswerSheet;

public class AnswerSheetFactory {

    public static AnswerSheet CreateAnswerSheet(){
        return new AnswerSheet("","",1,1);
    }

    //TODO: Vart ska listan på answersheets skapas?
    //TODO: Maka an answerSheetsFactory
    //TODO: Ska man ha en set av question-asnswered?
}
