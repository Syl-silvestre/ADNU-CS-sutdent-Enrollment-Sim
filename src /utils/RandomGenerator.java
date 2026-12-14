package utils;

import java.util.Random;

public final class RandomGenerator {

    private final Random random;

    public RandomGenerator() {
        random = new Random();
    }

    public RandomGenerator(long seed) {
        random = new Random(seed);
    }

    public int nextInt(int bound) {
        return random.nextInt(bound);
    }

    public double nextDouble() {
        return random.nextDouble();
    }

    public boolean nextBoolean() {
        return random.nextBoolean();
    }
}