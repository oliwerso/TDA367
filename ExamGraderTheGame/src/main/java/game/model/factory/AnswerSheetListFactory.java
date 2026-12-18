package game.model.factory;

import game.model.AnswerSheet;
import game.model.Question;
import game.model.generator.RandomGenerator;

import java.util.*;

public class AnswerSheetListFactory {
    AnswerSheetFactory AsFactory;
    RandomGenerator Rg;

    public AnswerSheetListFactory(){
        this.AsFactory = new AnswerSheetFactory();
        Rg = new RandomGenerator();
    }

    public List<AnswerSheet> createAnswerSheetList(List<Question> questions, String anonymousCode) {

        List<AnswerSheet> answerSheetList = new ArrayList<>();

        int pageNumber = 1;

        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            if (question == null) {
                continue;
            }

            AnswerSheet sheet = AsFactory.createAnswerSheet(i+1, question, pageNumber, anonymousCode);
            answerSheetList.add(sheet);
            pageNumber++;

        }

        return answerSheetList;
    }
}
