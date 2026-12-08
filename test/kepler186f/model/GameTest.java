package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameTest {

    @Test
    void opensOnTheHome() {
        Game game = new Game();
        assertEquals(GameState.HOME, game.getState());
    }

    @Test
    void startBeginsTheGame() {
        Game game = new Game();
        game.start();
        assertEquals(GameState.PLAYING, game.getState());
    }

    @Test
    void neonDoesNotMoveOnTheHome() {
        Game game = new Game();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void neonMovesDuringTheGame() {
        Game game = new Game();
        game.start();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x + Astronaut.STEP, game.getNeon().getX());
    }
}
