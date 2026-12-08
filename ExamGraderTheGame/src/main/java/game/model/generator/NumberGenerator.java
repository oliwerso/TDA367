package game.model.generator;

import java.util.Random;

public class NumberGenerator {
    private static final Random random = new Random();

    public static int generateAmountofSheet(int max){
        return random.nextInt(max-2,max+1);
    }

}
