package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OxygenTest {

    private final Oxygen oxygen = new Oxygen();

    @Test
    void isFullAtTheStart() {
        assertEquals(Oxygen.MAX, oxygen.getLevel());
        assertTrue(oxygen.isFull());
    }

    @Test
    void goesDownOverTime() {
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT; i++) {
            oxygen.tick();
        }
        assertEquals(Oxygen.MAX - 1, oxygen.getLevel());
    }

    @Test
    void doesNotGoDownTooEarly() {
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT - 1; i++) {
            oxygen.tick();
        }
        assertEquals(Oxygen.MAX, oxygen.getLevel());
    }

    @Test
    void neverGoesBelowZero() {
        oxygen.consume(Oxygen.MAX + 10);
        assertEquals(0, oxygen.getLevel());
        assertTrue(oxygen.isEmpty());
    }

    @Test
    void neverGoesAboveTheMaximum() {
        oxygen.consume(5);
        oxygen.refill(30);
        assertEquals(Oxygen.MAX, oxygen.getLevel());
    }

    @Test
    void refillGivesOxygenBack() {
        oxygen.consume(50);
        oxygen.refill(30);
        assertEquals(80, oxygen.getLevel());
        assertFalse(oxygen.isFull());
    }
}
