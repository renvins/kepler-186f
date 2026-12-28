package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BreathingPlantTest {

    private final BreathingPlant plant = new BreathingPlant(200, 200);
    private final Astronaut neon = new Astronaut("Neon", 200, 240);

    @Test
    void givesOxygenBack() {
        neon.getOxygen().consume(50);
        plant.use(neon);
        assertEquals(50 + BreathingPlant.OXYGEN, neon.getOxygen().getLevel());
    }

    @Test
    void cannotBeUsedTwice() {
        neon.getOxygen().consume(50);
        plant.use(neon);
        assertFalse(plant.isAvailable());
    }

    @Test
    void isNotWastedWhenTheOxygenIsFull() {
        plant.use(neon);
        assertTrue(plant.isAvailable());
        assertEquals(Oxygen.MAX, neon.getOxygen().getLevel());
    }
}
