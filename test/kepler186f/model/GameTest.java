package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    void onePlayerByDefault() {
        Game game = new Game();
        assertEquals(1, game.getPlayers());
    }

    @Test
    void chooseTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(2);
        assertEquals(2, game.getPlayers());
    }

    @Test
    void onlyOneOrTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(3);
        assertEquals(1, game.getPlayers());
    }

    @Test
    void cannotChangePlayersDuringTheGame() {
        Game game = new Game();
        game.start();
        game.selectPlayers(2);
        assertEquals(1, game.getPlayers());
    }

    @Test
    void startsOnTheLandingSite() {
        Game game = new Game();
        assertEquals("Sito di atterraggio", game.getLocation().getName());
    }

    @Test
    void astronautsStartOnFreeGround() {
        Game game = new Game();
        Location site = game.getLocation();
        assertTrue(site.isFree(game.getNeon().getX(), game.getNeon().getY(), Astronaut.SIZE));
        assertTrue(site.isFree(game.getXenon().getX(), game.getXenon().getY(), Astronaut.SIZE));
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

    @Test
    void xenonMovesWithTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(2);
        game.start();
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x - Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void xenonDoesNotMoveWithOnePlayer() {
        Game game = new Game();
        game.start();
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x, game.getXenon().getX());
    }
}
