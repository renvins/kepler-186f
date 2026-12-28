package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShuttleTest {

    private final Shuttle shuttle = new Shuttle(World.BARIUM);
    private final Astronaut neon = new Astronaut("Neon", 620, 260);

    @Test
    void nothingIsInstalledAtTheStart() {
        assertEquals(0, shuttle.getInstalledParts());
        assertFalse(shuttle.isSampleOnBoard());
    }

    @Test
    void installsAPart() {
        neon.getInventory().add(Item.ENERGY_CELL);
        shuttle.use(neon);
        assertTrue(shuttle.isInstalled(Item.ENERGY_CELL));
        assertEquals(1, shuttle.getInstalledParts());
    }

    @Test
    void theInstalledPartLeavesTheInventory() {
        neon.getInventory().add(Item.ANTENNA);
        shuttle.use(neon);
        assertFalse(neon.getInventory().contains(Item.ANTENNA));
    }

    @Test
    void installsTheThreePartsOneAtATime() {
        neon.getInventory().add(Item.ENERGY_CELL);
        neon.getInventory().add(Item.ANTENNA);
        neon.getInventory().add(Item.FULL_CONTAINER);
        for (int i = 1; i <= Shuttle.PARTS; i++) {
            shuttle.use(neon);
            assertEquals(i, shuttle.getInstalledParts());
        }
    }

    @Test
    void givesTheEmptyContainerOnlyOnce() {
        shuttle.use(neon);
        assertTrue(neon.getInventory().contains(Item.EMPTY_CONTAINER));
        Astronaut xenon = new Astronaut("Xenon", 620, 260);
        shuttle.use(xenon);
        assertTrue(xenon.getInventory().getItems().isEmpty());
    }

    @Test
    void theEmptyContainerIsNotAPart() {
        neon.getInventory().add(Item.EMPTY_CONTAINER);
        shuttle.use(neon);
        assertEquals(0, shuttle.getInstalledParts());
    }

    @Test
    void theSampleGoesOnBoard() {
        neon.getInventory().add(Item.RED_SAMPLE);
        shuttle.use(neon);
        assertTrue(shuttle.isSampleOnBoard());
        assertFalse(neon.getInventory().contains(Item.RED_SAMPLE));
        assertEquals(0, shuttle.getInstalledParts());
    }
}
