package game.model.Generator;

import java.lang.reflect.Type;
import java.util.Random;

public class IDGenerator {
    private static final Random random = new Random();
    private static String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static String numbers = "0123456789";

    public static String generatechars(){
        String s = "";
        for(int i = 0; i < 3; i++) {
            char letter = alphabet.charAt(random.nextInt(alphabet.length()));
            s += letter;
        }

        return s;
    }

    public static String generateints(){
        String s = "";
        for(int i = 0; i < 3; i++) {
            char letter = numbers.charAt(random.nextInt(numbers.length()));
            s += letter;
        }

        return s;
    }

    public static String generateID(String ExamCategory){
       return ExamCategory + "-" + generateints() + "-" + generatechars();
    }


}
