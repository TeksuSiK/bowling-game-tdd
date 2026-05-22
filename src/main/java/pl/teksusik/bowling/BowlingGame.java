package pl.teksusik.bowling;

public class BowlingGame {
    public static final int MAX_PINS = 10;

    int score = 0;

    public void roll(int pins) {
        if (pins < 0 || pins > MAX_PINS) {
            throw new IllegalArgumentException("Pins must be between 0 and " + MAX_PINS);
        }

        score += pins;
    }

    public int score() {
        return score;
    }
}
