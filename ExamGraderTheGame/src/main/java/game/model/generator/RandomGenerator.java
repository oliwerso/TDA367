package game.model.generator;

import java.util.Random;

public class RandomGenerator {
    Random random = new Random();
    public boolean happens(double probability) {
        return random.nextDouble() < probability;
    }

    public boolean generateBoolean() {
        return random.nextBoolean();
    }
    public int generateInt(int o, int b) {return random.nextInt(o,b+1);}

}
