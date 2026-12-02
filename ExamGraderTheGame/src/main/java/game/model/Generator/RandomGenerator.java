package game.model.Generator;

public class RandomGenerator {

    public boolean happens(double probability) {
        return Math.random() < probability;
    }
}
