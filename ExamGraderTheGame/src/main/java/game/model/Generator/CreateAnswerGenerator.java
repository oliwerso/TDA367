package game.model.Generator;

import game.model.Answer;
import game.service.ReadJSON;

import java.io.IOException;

public class CreateAnswerGenerator {
    //20% fel
    //string (svar), rätt/fel

    public String createAnswer(){
        ReadJSON loader = new ReadJSON();
        try {
            Answer answer = loader.load("questions.json", Answer.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;



    }


}
