package kepler186f.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AstronautTest {

    // Luogo senza rocce, per provare solo il movimento
    private final Location empty = new Location("Vuoto", List.of());

    @Test
    void movesRight() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.RIGHT, empty);
        assertEquals(100 + Astronaut.STEP, neon.getX());
        assertEquals(100, neon.getY());
    }

    @Test
    void movesLeft() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.LEFT, empty);
        assertEquals(100 - Astronaut.STEP, neon.getX());
    }

    @Test
    void movesUp() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.UP, empty);
        assertEquals(100 - Astronaut.STEP, neon.getY());
    }

    @Test
    void movesDown() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.DOWN, empty);
        assertEquals(100 + Astronaut.STEP, neon.getY());
    }

    @Test
    void doesNotLeaveFromTheLeft() {
        Astronaut neon = new Astronaut("Neon", 0, 100);
        neon.move(Direction.LEFT, empty);
        assertEquals(0, neon.getX());
    }

    @Test
    void doesNotLeaveFromTheRight() {
        Astronaut neon = new Astronaut("Neon", Game.WIDTH - Astronaut.SIZE, 100);
        neon.move(Direction.RIGHT, empty);
        assertEquals(Game.WIDTH - Astronaut.SIZE, neon.getX());
    }

    @Test
    void doesNotLeaveFromTheTop() {
        Astronaut neon = new Astronaut("Neon", 100, 0);
        neon.move(Direction.UP, empty);
        assertEquals(0, neon.getY());
    }

    @Test
    void doesNotLeaveFromTheBottom() {
        Astronaut neon = new Astronaut("Neon", 100, Game.HEIGHT - Astronaut.SIZE);
        neon.move(Direction.DOWN, empty);
        assertEquals(Game.HEIGHT - Astronaut.SIZE, neon.getY());
    }

    @Test
    void stopsExactlyAtTheEdge() {
        Astronaut neon = new Astronaut("Neon", 1, 100);
        neon.move(Direction.LEFT, empty);
        assertEquals(0, neon.getX());
    }

    @Test
    void doesNotWalkThroughARock() {
        Location location = new Location("Test", List.of(new Rock(200, 100, 50, 50)));
        Astronaut neon = new Astronaut("Neon", 200 - Astronaut.SIZE, 100);
        neon.move(Direction.RIGHT, location);
        assertEquals(200 - Astronaut.SIZE, neon.getX());
    }

    @Test
    void walksAlongARock() {
        Location location = new Location("Test", List.of(new Rock(200, 100, 50, 50)));
        Astronaut neon = new Astronaut("Neon", 200 - Astronaut.SIZE, 100);
        neon.move(Direction.DOWN, location);
        assertEquals(100 + Astronaut.STEP, neon.getY());
    }

    @Test
    void moveToPutsTheAstronautSomewhereElse() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.moveTo(500, 300);
        assertEquals(500, neon.getX());
        assertEquals(300, neon.getY());
    }

    @Test
    void startsFacingDown() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        assertEquals(Direction.DOWN, neon.getFacing());
    }

    @Test
    void facesTheDirectionOfTheMovement() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.LEFT, empty);
        assertEquals(Direction.LEFT, neon.getFacing());
    }

    @Test
    void turnsTowardsARockEvenIfItCannotMove() {
        Location location = new Location("Test", List.of(new Rock(200, 100, 50, 50)));
        Astronaut neon = new Astronaut("Neon", 200 - Astronaut.SIZE, 100);
        neon.move(Direction.RIGHT, location);
        assertEquals(Direction.RIGHT, neon.getFacing());
        assertEquals(200 - Astronaut.SIZE, neon.getX());
    }

    @Test
    void movesMoreSlowlyWithTheFullContainer() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.getInventory().add(Item.FULL_CONTAINER);
        neon.move(Direction.RIGHT, empty);
        assertEquals(100 + Astronaut.HEAVY_STEP, neon.getX());
        assertTrue(Astronaut.HEAVY_STEP < Astronaut.STEP);
    }

    @Test
    void theEmptyContainerIsNotHeavy() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.getInventory().add(Item.EMPTY_CONTAINER);
        neon.move(Direction.RIGHT, empty);
        assertEquals(100 + Astronaut.STEP, neon.getX());
    }

    @Test
    void faintsWithoutOxygen() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        assertFalse(neon.isFainted());
        neon.getOxygen().consume(Oxygen.MAX);
        assertTrue(neon.isFainted());
    }

    @Test
    void doesNotMoveWhenFainted() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.getOxygen().consume(Oxygen.MAX);
        neon.move(Direction.RIGHT, empty);
        assertEquals(100, neon.getX());
    }
}
