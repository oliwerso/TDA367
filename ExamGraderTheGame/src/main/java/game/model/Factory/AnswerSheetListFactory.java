package game.model.Factory;

import game.model.AnswerSheet;
import game.model.Generator.RandomGenerator;
import game.model.RandomizationType;

import java.util.*;

public class AnswerSheetListFactory {
    AnswerSheetFactory ASFactory;
    RandomGenerator RG;

    public AnswerSheetListFactory(){
        this.ASFactory = new AnswerSheetFactory();
        RG = new RandomGenerator();
    }

    public List<AnswerSheet> CreateAnswerSheetList(List<Integer> questions, Map<Integer,List<String>> answersDict, String anonymousCode) {

        List<AnswerSheet> answerSheetList = new ArrayList<>();

        int pageNumber = 1;

        for (int questionNumber : questions) {

            int amountOfSheets = RG.generateInt(1,2); // Slumpa antal sidor
            List<String> answers = answersDict.get(questionNumber);

            for (int i = 0; i < amountOfSheets; i++) {

                AnswerSheet sheet = ASFactory.createAnswerSheet(questionNumber, pageNumber, answers, anonymousCode);
                answerSheetList.add(sheet);
                pageNumber++;
            }
        }

        return answerSheetList;
    }
}
