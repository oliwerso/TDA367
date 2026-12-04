package game.model.Factory;

import game.model.AnswerSheet;
import game.model.Generator.RandomGenerator;
import game.model.RandomizationType;

import java.util.*;

public class AnswerSheetListFactory {
    AnswerSheetFactory ASFactory;
    RandomGenerator RG;
    public AnswerSheetListFactory(AnswerSheetFactory ASFactory){}
    public AnswerSheetListFactory(){
        this.ASFactory = new AnswerSheetFactory();
        RG = new RandomGenerator();
    }

    public List<AnswerSheet> CreateAnswerSheetList(List<Integer> questions, Map<Integer,String> answersDict, String anonymousCode) {

        List<AnswerSheet> answerSheetList = new ArrayList<>();

        int pageNumber = 1;

        for (int questionNumber : questions) {

            int amountOfSheets = RG.generateInt(1,2); // Slumpa antal sidor

            for (int i = 0; i < amountOfSheets; i++) {

                AnswerSheet sheet = AnswerSheetFactory.createAnswerSheet(questionNumber, pageNumber, answersDict,anonymousCode);
                answerSheetList.add(sheet);
                pageNumber++;
            }
        }

        return answerSheetList;
    }
}
