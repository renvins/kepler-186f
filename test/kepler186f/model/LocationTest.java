package kepler186f.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocationTest {

    @Test
    void isFreeWithoutRocks() {
        Location location = new Location("Vuoto", List.of());
        assertTrue(location.isFree(100, 100, Astronaut.SIZE));
    }

    @Test
    void isNotFreeOnARock() {
        Location location = new Location("Test", List.of(new Rock(100, 100, 50, 50)));
        assertFalse(location.isFree(110, 110, Astronaut.SIZE));
    }

    @Test
    void hasNoExitsIfNoneAreGiven() {
        Location location = new Location("Vuoto", List.of());
        assertTrue(location.getExits().isEmpty());
    }

    @Test
    void keepsItsExits() {
        Exit exit = new Exit(0, 280, 40, 160, "Lago Specchio", 80, 344);
        Location location = new Location("Test", List.of(), List.of(exit));
        assertEquals(List.of(exit), location.getExits());
    }
}
