package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LakeTest {

    private final Lake lake = new Lake(World.WATER);
    private final Astronaut neon = new Astronaut("Neon", 380, 344);

    @Test
    void fillsTheEmptyContainer() {
        neon.getInventory().add(Item.EMPTY_CONTAINER);
        lake.use(neon);
        assertTrue(neon.getInventory().contains(Item.FULL_CONTAINER));
        assertFalse(neon.getInventory().contains(Item.EMPTY_CONTAINER));
    }

    @Test
    void withoutTheContainerNothingHappens() {
        String message = lake.use(neon);
        assertTrue(neon.getInventory().getItems().isEmpty());
        assertTrue(message.contains("contenitore"));
    }

    @Test
    void theContainerIsFilledOnlyOnce() {
        neon.getInventory().add(Item.FULL_CONTAINER);
        String message = lake.use(neon);
        assertTrue(message.contains("già pieno"));
    }
}
