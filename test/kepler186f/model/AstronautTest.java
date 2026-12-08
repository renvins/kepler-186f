package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AstronautTest {

    @Test
    void movesRight() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.RIGHT);
        assertEquals(100 + Astronaut.STEP, neon.getX());
        assertEquals(100, neon.getY());
    }

    @Test
    void movesLeft() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.LEFT);
        assertEquals(100 - Astronaut.STEP, neon.getX());
    }

    @Test
    void movesUp() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.UP);
        assertEquals(100 - Astronaut.STEP, neon.getY());
    }

    @Test
    void movesDown() {
        Astronaut neon = new Astronaut("Neon", 100, 100);
        neon.move(Direction.DOWN);
        assertEquals(100 + Astronaut.STEP, neon.getY());
    }

    @Test
    void doesNotLeaveFromTheLeft() {
        Astronaut neon = new Astronaut("Neon", 0, 100);
        neon.move(Direction.LEFT);
        assertEquals(0, neon.getX());
    }

    @Test
    void doesNotLeaveFromTheRight() {
        Astronaut neon = new Astronaut("Neon", Game.WIDTH - Astronaut.SIZE, 100);
        neon.move(Direction.RIGHT);
        assertEquals(Game.WIDTH - Astronaut.SIZE, neon.getX());
    }

    @Test
    void doesNotLeaveFromTheTop() {
        Astronaut neon = new Astronaut("Neon", 100, 0);
        neon.move(Direction.UP);
        assertEquals(0, neon.getY());
    }

    @Test
    void doesNotLeaveFromTheBottom() {
        Astronaut neon = new Astronaut("Neon", 100, Game.HEIGHT - Astronaut.SIZE);
        neon.move(Direction.DOWN);
        assertEquals(Game.HEIGHT - Astronaut.SIZE, neon.getY());
    }

    @Test
    void stopsExactlyAtTheEdge() {
        Astronaut neon = new Astronaut("Neon", 1, 100);
        neon.move(Direction.LEFT);
        assertEquals(0, neon.getX());
    }
}
