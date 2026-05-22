package pl.teksusik.bowling;

public class BowlingGame {
    int score = 0;

    public void roll(int pins) {
        if (pins < 0 || pins > 10) {
            throw new IllegalArgumentException("Pins must be between 0 and 10");
        }

        score += pins;
    }

    public int score() {
        return score;
    }
}
