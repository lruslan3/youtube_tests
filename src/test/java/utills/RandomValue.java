package utills;

import java.util.Random;

public class RandomValue {

    private static final Random RANDOM = new Random();

    public static String generateRandomDigits() {
        int length = RANDOM.nextInt(3) + 2;
        StringBuilder digits = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            digits.append(RANDOM.nextInt(10));
        }

        return digits.toString();
    }
}
