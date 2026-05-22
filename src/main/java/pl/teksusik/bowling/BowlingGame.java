package pl.teksusik.bowling;

public class BowlingGame {
    public static final int MAX_PINS = 10;

    private final int[] rolls = new int[21];
    private int currentRoll = 0;

    public void roll(int pins) {
        if (pins < 0 || pins > MAX_PINS) {
            throw new IllegalArgumentException("Pins must be between 0 and " + MAX_PINS);
        }

        rolls[currentRoll++] = pins;
    }

    public int score() {
        int score = 0;
        int rollIndex = 0;

        for (int frame = 0; frame < 10; frame++) {
            if (rolls[rollIndex] == 10) {
                score += 10 + rolls[rollIndex + 1] + rolls[rollIndex + 2];
                rollIndex += 1;
            } else if ((rolls[rollIndex] + rolls[rollIndex + 1]) == 10) {
                score += (10 + rolls[rollIndex + 2]);
                rollIndex += 2;
            } else {
                score += (rolls[rollIndex] + rolls[rollIndex + 1]);
                rollIndex += 2;
            }
        }

        return score;
    }
}
