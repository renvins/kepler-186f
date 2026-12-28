package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldTest {

    private final World world = new World();

    @Test
    void hasFiveLocations() {
        assertEquals(5, world.getLocations().size());
    }

    @Test
    void landingSiteHasRocks() {
        assertFalse(world.get(World.LANDING_SITE).getRocks().isEmpty());
    }

    @Test
    void everyExitLeadsToAnExistingLocation() {
        for (Location location : world.getLocations()) {
            for (Exit exit : location.getExits()) {
                assertNotNull(world.get(exit.getTarget()));
            }
        }
    }

    @Test
    void astronautsArriveOnFreeGroundAwayFromTheExits() {
        for (Location location : world.getLocations()) {
            for (Exit exit : location.getExits()) {
                Location target = world.get(exit.getTarget());
                Astronaut neon = new Astronaut("Neon", exit.getArrivalX(), exit.getArrivalY());
                Astronaut xenon = new Astronaut("Xenon", exit.getArrivalX(), exit.getArrivalY() + Game.PARTNER_GAP);
                assertTrue(target.isFree(neon.getX(), neon.getY(), Astronaut.SIZE));
                assertTrue(target.isFree(xenon.getX(), xenon.getY(), Astronaut.SIZE));
                for (Exit other : target.getExits()) {
                    assertFalse(other.contains(neon));
                    assertFalse(other.contains(xenon));
                }
            }
        }
    }

    @Test
    void theCaveLeadsToThePlateau() {
        boolean found = false;
        for (Exit exit : world.get(World.CAVE).getExits()) {
            if (exit.getTarget().equals(World.PLATEAU)) {
                found = true;
            }
        }
        assertTrue(found);
    }

    @Test
    void theBariumIsOnTheLandingSite() {
        assertTrue(world.get(World.LANDING_SITE).getRocks().contains(World.BARIUM));
    }

    @Test
    void everythingCanBeReached() {
        for (Location location : world.getLocations()) {
            for (Interactable thing : location.getInteractables()) {
                Astronaut neon = new Astronaut("Neon", thing.getX(), thing.getY() + thing.getHeight());
                assertTrue(location.isFree(neon.getX(), neon.getY(), Astronaut.SIZE));
                assertSame(thing, location.closestTo(neon));
            }
        }
    }

    @Test
    void theForestHasThreeBreathingPlants() {
        int plants = 0;
        for (Interactable thing : world.get(World.FOREST).getInteractables()) {
            if (thing instanceof BreathingPlant) {
                plants++;
            }
        }
        assertEquals(3, plants);
    }
}
