package pl.teksusik.bowling;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BowlingGameTest {
    private BowlingGame game;

    @BeforeEach
    public void setUp() {
        game = new BowlingGame();
    }

    public void rollMany(int times, int pins) {
        for (int i = 0; i < times; i++) {
            game.roll(pins);
        }
    }

    public void rollMany(int... pins) {
        for (int pin : pins) {
            game.roll(pin);
        }
    }

    @Test
    public void gutter_game() {
        rollMany(20, 0);

        assertEquals(0, game.score());
    }

    @Test
    public void all_ones_game() {
        rollMany(20, 1);

        assertEquals(20, game.score());
    }

    @Test
    public void negative_roll() {
        assertThrows(IllegalArgumentException.class, () -> game.roll(-1));
    }

    @Test
    public void above_max_pin_roll() {
        assertThrows(IllegalArgumentException.class, () -> game.roll(BowlingGame.MAX_PINS + 1));
    }

    @Test
    public void spare_bonus_game() {
        rollMany(2, 5);
        rollMany(1, 5);
        rollMany(17, 0);

        assertEquals(20, game.score());
    }

    @Test
    public void strike_bonus_game() {
        rollMany(1, 10);
        rollMany(2, 5);
        rollMany(16, 0);

        assertEquals(30, game.score());
    }

    @Test
    public void perfect_game() {
        rollMany(12, 10);

        assertEquals(300, game.score());
    }

    @Test
    public void frame_sum_over_10() {
        game.roll(6);

        assertThrows(IllegalArgumentException.class, () -> game.roll(5));
    }

    @Test
    public void roll_after_game_over() {
        rollMany(20, 0);

        assertThrows(IllegalStateException.class, () -> game.roll(0));
    }

    @Test
    public void score_before_game_over() {
        rollMany(10, 0);

        assertThrows(IllegalStateException.class, () -> game.score());
    }

    @Test
    public void tenth_frame_strike_two_bonus_rolls() {
        rollMany(18, 0);
        game.roll(10);
        game.roll(3);
        game.roll(4);

        assertEquals(17, game.score());
    }

    @Test
    public void tenth_frame_spare_one_bonus_roll() {
        rollMany(18, 0);
        game.roll(5);
        game.roll(5);
        game.roll(4);

        assertEquals(14, game.score());
    }

    @Test
    public void tenth_frame_two_rolls_over_ten() {
        rollMany(18, 0);
        game.roll(5);

        assertThrows(IllegalArgumentException.class, () -> game.roll(6));
    }

    @Test
    public void tenth_frame_strike_then_two_rolls() {
        rollMany(18, 0);
        game.roll(10);
        game.roll(6);
        game.roll(4);

        assertEquals(20, game.score());
    }

    @Test
    public void tenth_frame_strike_then_two_rolls_over_ten_rejected() {
        rollMany(18, 0);
        game.roll(10);
        game.roll(6);

        assertThrows(IllegalArgumentException.class, () -> game.roll(5));
    }

    @Test
    public void tenth_frame_strike_then_strike_then_any_roll_allowed() {
        rollMany(18, 0);
        game.roll(10);
        game.roll(10);
        game.roll(5);

        assertEquals(25, game.score());
    }

    @Test
    public void tenth_frame_strike_then_two_rolls_filling_frame() {
        rollMany(18, 0);
        game.roll(10);
        game.roll(6);
        game.roll(4);

        assertEquals(20, game.score());
    }

    @Test
    public void tenth_frame_spare_then_bonus_roll() {
        rollMany(18, 0);
        game.roll(4);
        game.roll(6);
        game.roll(7);

        assertEquals(17, game.score());
    }

    @Test
    public void tenth_frame_spare_then_strike_bonus() {
        rollMany(18, 0);
        game.roll(4);
        game.roll(6);
        game.roll(10);

        assertEquals(20, game.score());
    }

    @Test
    public void tenth_frame_no_bonus_when_open() {
        rollMany(18, 0);
        game.roll(4);
        game.roll(5);

        assertThrows(IllegalStateException.class, () -> game.roll(6));
    }

    @Test
    public void tenth_frame_open_second_roll_over() {
        rollMany(18, 0);
        game.roll(4);

        assertThrows(IllegalArgumentException.class, () -> game.roll(7));
    }

    // https://devlead.io/CodeKata/TestDrivenBowling
    @Test
    public void mixed_game() {
        int[] pins = {1, 4, 4, 5, 6, 4, 5, 5, 10, 0, 1, 7, 3, 6, 4, 10, 2, 8, 6};
        rollMany(pins);

        assertEquals(133, game.score());
    }
}
