package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DroppedItemTest {

    private final DroppedItem antenna = new DroppedItem(Item.ANTENNA, 200, 200);
    private final Astronaut neon = new Astronaut("Neon", 200, 240);

    @Test
    void goesIntoTheInventory() {
        antenna.use(neon);
        assertTrue(neon.getInventory().contains(Item.ANTENNA));
    }

    @Test
    void leavesTheScreenOncePickedUp() {
        assertTrue(antenna.isAvailable());
        antenna.use(neon);
        assertFalse(antenna.isAvailable());
    }

    @Test
    void theMessageSaysWhatWasPickedUp() {
        assertTrue(antenna.use(neon).contains(Item.ANTENNA.getName()));
    }

    @Test
    void theDistanceIsTheSpaceBetweenItemAndAstronaut() {
        // L'oggetto finisce a y = 232, Neon inizia a y = 240
        assertEquals(8, antenna.distanceTo(neon));
        neon.moveTo(200, 210);
        assertEquals(0, antenna.distanceTo(neon));
    }
}
