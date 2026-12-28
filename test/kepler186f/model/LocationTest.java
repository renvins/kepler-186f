package kepler186f.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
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

    private final DroppedItem near = new DroppedItem(Item.ANTENNA, 100, 100);
    private final DroppedItem far = new DroppedItem(Item.ENERGY_CELL, 160, 100);
    private final Location withItems = new Location("Test", List.of(), List.of(), List.of(far, near));

    @Test
    void findsTheClosestItem() {
        assertSame(near, withItems.closestTo(new Astronaut("Neon", 100, 140)));
    }

    @Test
    void ignoresWhatWasAlreadyPickedUp() {
        Astronaut neon = new Astronaut("Neon", 120, 140);
        near.use(neon);
        assertSame(far, withItems.closestTo(neon));
    }

    @Test
    void ignoresWhatIsTooFar() {
        assertNull(withItems.closestTo(new Astronaut("Neon", 600, 600)));
    }
}
