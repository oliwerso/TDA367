package game.model.factory;

import game.model.AnswerSheet;
import game.model.generator.RandomGenerator;

import java.util.*;

public class AnswerSheetListFactory {
    AnswerSheetFactory AsFactory;
    RandomGenerator Rg;

    public AnswerSheetListFactory(){
        this.AsFactory = new AnswerSheetFactory();
        Rg = new RandomGenerator();
    }

    public List<AnswerSheet> createAnswerSheetList(List<Integer> questions, Map<Integer,List<String>> answersDict, String anonymousCode) {

        List<AnswerSheet> answerSheetList = new ArrayList<>();

        int pageNumber = 1;

        for (int questionNumber : questions) {

            int amountOfSheets = Rg.generateInt(1,2); // Slumpa antal sidor
            List<String> answers = answersDict.get(questionNumber);

            for (int i = 0; i < amountOfSheets; i++) {

                AnswerSheet sheet = AsFactory.createAnswerSheet(questionNumber, pageNumber, answers, anonymousCode);
                answerSheetList.add(sheet);
                pageNumber++;
            }
        }

        return answerSheetList;
    }
}
