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
    void startGoesFromTheHomeToTheBriefing() {
        game.start();
        assertInstanceOf(BriefingState.class, game.getState());
        assertTrue(game.isBriefing());
        assertFalse(game.isHome());
    }

    @Test
    void closingTheBriefingBeginsTheGame() {
        game.start();
        game.start();
        assertFalse(game.isBriefing());
        assertInstanceOf(PlayingState.class, game.getState());
        assertFalse(game.isHome());
    }

    @Test
    void startDoesNothingDuringTheGame() {
        game.start();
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

    @Test
    void helpGoesBackToTheBriefing() {
        game.start();
        game.toggleHelp();
        assertTrue(game.isHelpOpen());
        assertTrue(game.isBriefing());
        game.toggleHelp();
        assertInstanceOf(BriefingState.class, game.getState());
    }

    @Test
    void nobodyMovesDuringTheBriefing() {
        game.start();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void theOxygenDoesNotGoDownDuringTheBriefing() {
        game.start();
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT; i++) {
            game.tick();
        }
        assertTrue(game.getNeon().getOxygen().isFull());
    }
}
