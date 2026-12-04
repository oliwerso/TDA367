package game.model.Generator;

import java.lang.reflect.Type;
import java.util.Random;

public class IDGenerator {
    private static final Random random = new Random();
    private static final String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String numbers = "0123456789";

    public static String generateChars(){
        StringBuilder s = new StringBuilder();
        for(int i = 0; i < 3; i++) {
            char letter = alphabet.charAt(random.nextInt(alphabet.length()));
            s.append(letter);
        }

        return s.toString();
    }

    public static String generateInts(){
        String s = "";
        for(int i = 0; i < 3; i++) {
            char letter = numbers.charAt(random.nextInt(numbers.length()));
            s += letter;
        }

        return s;
    }

    public static String generateID(String ExamCategory){
       return ExamCategory + "-" + generateInts() + "-" + generateChars();
    }

    public static String generateIncorrectID(String id, String idStart) {

        StringBuilder result = new StringBuilder(id);


        int index = random.nextInt(idStart.length()+1, 13);

        char original = result.charAt(index);
        char replacement;

        if (Character.isDigit(original)) {
            do {
                replacement = numbers.charAt(random.nextInt(numbers.length()));
            } while (replacement == original);
        } else {
            do {
                replacement = alphabet.charAt(random.nextInt(alphabet.length()));
            } while (replacement == original);
        }

        result.setCharAt(index, replacement);

        return result.toString();
    }

}
