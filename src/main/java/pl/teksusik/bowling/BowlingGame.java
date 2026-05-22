package pl.teksusik.bowling;

public class BowlingGame {
    public static final int MAX_PINS = 10;
    public static final int FRAMES = 10;
    public static final int MAX_ROLLS = 21;

    private final int[] rolls = new int[MAX_ROLLS];
    private int currentRoll = 0;

    private int pinsStanding = MAX_PINS;
    private int frameNumber = 1;

    private boolean firstRollInFrame = true;
    private int pinsInCurrentFrame = 0;
    private int tenthFrameRolls = 0;

    public void roll(int pins) {
        if (isGameOver()) {
            throw new IllegalStateException("Game is over");
        }

        if (pins < 0 || pins > MAX_PINS) {
            throw new IllegalArgumentException("Pins must be between 0 and " + MAX_PINS);
        }

        validateFrame(pins);

        rolls[currentRoll++] = pins;
        updateFrameState(pins);
    }

    public int score() {
        if (!isGameOver()) {
            throw new IllegalStateException("Game is not over yet");
        }

        int score = 0;
        int rollIndex = 0;

        for (int frame = 0; frame < FRAMES; frame++) {
            if (isStrike(rollIndex)) {
                score += MAX_PINS + strikeBonus(rollIndex);
                rollIndex += 1;
            } else if (isSpare(rollIndex)) {
                score += MAX_PINS + spareBonus(rollIndex);
                rollIndex += 2;
            } else {
                score += sumOfFrame(rollIndex);
                rollIndex += 2;
            }
        }

        return score;
    }

    private void validateFrame(int pins) {
        if (frameNumber < FRAMES) {
            if (!firstRollInFrame && (pinsInCurrentFrame + pins > MAX_PINS)) {
                throw new IllegalArgumentException("Frame total pins cannot exceed " + MAX_PINS);
            }
        } else {
            validateTenthFrame(pins);
        }
    }

    private void validateTenthFrame(int pins) {
        if (pins > pinsStanding) {
            throw new IllegalArgumentException("Frame total pins cannot exceed " + MAX_PINS);
        }
    }

    private void updateFrameState(int pins) {
        if (frameNumber < FRAMES) {
            updateRegularFrame(pins);
        } else {
            updateTenthFrame(pins);
        }
    }

    private void updateRegularFrame(int pins) {
        if (firstRollInFrame && pins == MAX_PINS) {
            firstRollInFrame = true;
            pinsInCurrentFrame = 0;
            frameNumber++;
        } else if (firstRollInFrame) {
            firstRollInFrame = false;
            pinsInCurrentFrame = pins;
        } else {
            firstRollInFrame = true;
            pinsInCurrentFrame = 0;
            frameNumber++;
        }
    }

    private void updateTenthFrame(int pins) {
        tenthFrameRolls++;
        pinsInCurrentFrame += pins;

        pinsStanding -= pins;
        // For bonus shot
        if (pinsStanding == 0) {
            pinsStanding = MAX_PINS;
        }

        boolean isBonus = pinsInCurrentFrame >= MAX_PINS;
        int allowedRolls = isBonus ? 3 : 2;

        if (tenthFrameRolls >= allowedRolls) {
            frameNumber++;
        }
    }

    private boolean isStrike(int rollIndex) {
        return rolls[rollIndex] == MAX_PINS;
    }

    private boolean isSpare(int rollIndex) {
        return (rolls[rollIndex] + rolls[rollIndex + 1]) == MAX_PINS;
    }

    private int strikeBonus(int rollIndex) {
        return rolls[rollIndex + 1] +  rolls[rollIndex + 2];
    }

    private int spareBonus(int rollIndex) {
        return rolls[rollIndex + 2];
    }

    private int sumOfFrame(int rollIndex) {
        return rolls[rollIndex] + rolls[rollIndex + 1];
    }

    public boolean isGameOver() {
        return frameNumber > FRAMES;
    }
}
