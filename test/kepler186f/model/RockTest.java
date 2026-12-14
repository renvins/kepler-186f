package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RockTest {

    private final Rock rock = new Rock(100, 100, 50, 50);

    @Test
    void overlapsWhenOnTop() {
        assertTrue(rock.overlaps(110, 110, Astronaut.SIZE));
    }

    @Test
    void overlapsWhenPartlyInside() {
        assertTrue(rock.overlaps(80, 80, Astronaut.SIZE));
    }

    @Test
    void doesNotOverlapWhenFar() {
        assertFalse(rock.overlaps(300, 300, Astronaut.SIZE));
    }

    @Test
    void doesNotOverlapWhenJustTouching() {
        assertFalse(rock.overlaps(100 - Astronaut.SIZE, 100, Astronaut.SIZE));
    }
}
