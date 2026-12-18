package kepler186f.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameStateTest {

    private final Game game = new Game();

    @Test
    void theGameOpensInTheHomeState() {
        assertInstanceOf(HomeState.class, game.getState());
        assertTrue(game.isHome());
    }

    @Test
    void startGoesFromTheHomeToTheGame() {
        game.start();
        assertInstanceOf(PlayingState.class, game.getState());
        assertFalse(game.isHome());
    }

    @Test
    void startDoesNothingDuringTheGame() {
        game.start();
        GameState playing = game.getState();
        game.start();
        assertSame(playing, game.getState());
    }

    @Test
    void helpGoesBackToTheHome() {
        game.toggleHelp();
        assertInstanceOf(HelpState.class, game.getState());
        assertTrue(game.isHome());
        game.toggleHelp();
        assertInstanceOf(HomeState.class, game.getState());
    }

    @Test
    void helpGoesBackToTheGame() {
        game.start();
        GameState playing = game.getState();
        game.toggleHelp();
        assertInstanceOf(HelpState.class, game.getState());
        game.toggleHelp();
        assertSame(playing, game.getState());
    }

    @Test
    void otherCommandsDoNothingWhileHelpIsOpen() {
        game.toggleHelp();
        game.selectPlayers(2);
        game.start();
        assertInstanceOf(HelpState.class, game.getState());
        assertEquals(1, game.getPlayers());
    }
}
