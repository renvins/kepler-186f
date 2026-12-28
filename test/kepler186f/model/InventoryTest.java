package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventoryTest {

    private final Inventory inventory = new Inventory();

    @Test
    void isEmptyAtTheStart() {
        assertTrue(inventory.getItems().isEmpty());
    }

    @Test
    void containsWhatWasAdded() {
        inventory.add(Item.ANTENNA);
        assertTrue(inventory.contains(Item.ANTENNA));
        assertFalse(inventory.contains(Item.ENERGY_CELL));
    }

    @Test
    void removesAnItem() {
        inventory.add(Item.ANTENNA);
        inventory.add(Item.RED_SAMPLE);
        inventory.remove(Item.ANTENNA);
        assertFalse(inventory.contains(Item.ANTENNA));
        assertEquals(1, inventory.getItems().size());
    }
}
