package game.model.Generator;

import java.util.List;
import java.util.Random;

public class NumberGenerator {
    private static final Random random = new Random();

    public static int GenerateAmountofSheet(int max){
        return random.nextInt(max-2,max+1);
    }

}
