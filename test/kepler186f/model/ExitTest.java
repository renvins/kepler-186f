package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExitTest {

    private final Exit exit = new Exit(0, 280, 40, 160, "Lago Specchio", 80, 344);

    @Test
    void containsAnAstronautOnIt() {
        assertTrue(exit.contains(new Astronaut("Neon", 10, 300)));
    }

    @Test
    void doesNotContainAnAstronautFarAway() {
        assertFalse(exit.contains(new Astronaut("Neon", 500, 300)));
    }

    @Test
    void doesNotContainAnAstronautJustOutside() {
        assertFalse(exit.contains(new Astronaut("Neon", 40, 300)));
    }

    @Test
    void knowsWhereItLeads() {
        assertEquals("Lago Specchio", exit.getTarget());
        assertEquals(80, exit.getArrivalX());
        assertEquals(344, exit.getArrivalY());
    }
}
