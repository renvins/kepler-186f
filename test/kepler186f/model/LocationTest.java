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
    void landingSiteHasNameAndRocks() {
        Location site = Location.landingSite();
        assertEquals("Sito di atterraggio", site.getName());
        assertFalse(site.getRocks().isEmpty());
    }
}
