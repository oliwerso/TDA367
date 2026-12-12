package game.model.Generator;

import com.fasterxml.jackson.core.type.TypeReference;
import game.model.Answer;
import game.model.CalculationPart;
import game.model.Question;
import game.service.ReadJSON;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.io.IOException;

public class AnswerGenerator {

    private final Random random = new Random();
    private final double errorRisk = 0.25;
    private final List<Question> questions;
    private int currentQuestionIndex = 0;

    public AnswerGenerator(String fileName) {
        ReadJSON loader = new ReadJSON();

        try {questions = loader.load(fileName,   //använd här "game/questions.json"
                    new TypeReference<List<Question>>(){}
            );
            Collections.shuffle(questions);

        } catch (IOException e) {
            throw new RuntimeException("Could not load questions JSONfile", e);
        }
    }

    public Question getRandomQuestion(){
        if (currentQuestionIndex >= questions.size()){
            currentQuestionIndex = 0;
            return questions.get(currentQuestionIndex++);
        }
        return questions.get(currentQuestionIndex++);
    }

    public Answer createAnswer(Question question){
        StringBuilder answer = new StringBuilder();
        boolean isCorrect = true;

        for (CalculationPart part: question.getCalculationParts()){
            boolean correct = random.nextDouble() >= errorRisk;
            String chosenAnswer;

            if (correct){
                chosenAnswer = part.getCorrectAnswer();
            }
            else {
                List<String> incorrectAnswers = new ArrayList<>();

                for (String possibleAnswer: part.getPossibleAnswers()){
                    if (!possibleAnswer.equals(part.getCorrectAnswer())){
                        incorrectAnswers.add(possibleAnswer);
                    }
                }

                if (incorrectAnswers.isEmpty()){
                    chosenAnswer = part.getCorrectAnswer();
                }
                else {
                    chosenAnswer = incorrectAnswers.get(random.nextInt(incorrectAnswers.size()));
                    isCorrect = false;
                }
            }

            if (!answer.isEmpty()) {
                answer.append("\n => ");
            }
            answer.append(chosenAnswer);
        }
        return new Answer(answer.toString(), isCorrect);
    }
}

