package kepler186f.controller;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KeyboardControllerTest {

    private final Game game = new Game();
    private final KeyboardController controller = new KeyboardController(game);

    // Preme e rilascia un tasto
    private void tap(int keyCode) {
        controller.press(keyCode);
        controller.release(keyCode);
    }

    @Test
    void enterStartsTheGame() {
        tap(KeyEvent.VK_ENTER);
        assertFalse(game.isHome());
    }

    @Test
    void keysOneAndTwoChooseThePlayers() {
        tap(KeyEvent.VK_2);
        assertEquals(2, game.getPlayers());
        tap(KeyEvent.VK_1);
        assertEquals(1, game.getPlayers());
    }

    @Test
    void wasdMovesNeon() {
        tap(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        int y = game.getNeon().getY();

        controller.press(KeyEvent.VK_D);
        controller.update();
        assertEquals(x + Astronaut.STEP, game.getNeon().getX());
        controller.release(KeyEvent.VK_D);

        controller.press(KeyEvent.VK_S);
        controller.update();
        assertEquals(y + Astronaut.STEP, game.getNeon().getY());
    }

    @Test
    void neonKeepsMovingWhileTheKeyIsHeld() {
        tap(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        controller.press(KeyEvent.VK_D);
        controller.update();
        controller.update();
        assertEquals(x + 2 * Astronaut.STEP, game.getNeon().getX());
    }

    @Test
    void neonStopsWhenTheKeyIsReleased() {
        tap(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        tap(KeyEvent.VK_D);
        controller.update();
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void arrowsMoveXenon() {
        tap(KeyEvent.VK_2);
        tap(KeyEvent.VK_ENTER);
        int x = game.getXenon().getX();
        controller.press(KeyEvent.VK_RIGHT);
        controller.update();
        assertEquals(x + Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void arrowsDoNotMoveNeon() {
        tap(KeyEvent.VK_2);
        tap(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        controller.press(KeyEvent.VK_RIGHT);
        controller.update();
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void neonAndXenonMoveTogether() {
        tap(KeyEvent.VK_2);
        tap(KeyEvent.VK_ENTER);
        int neonX = game.getNeon().getX();
        int xenonX = game.getXenon().getX();
        controller.press(KeyEvent.VK_A);
        controller.press(KeyEvent.VK_RIGHT);
        controller.update();
        assertEquals(neonX - Astronaut.STEP, game.getNeon().getX());
        assertEquals(xenonX + Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void hOpensAndClosesTheHelp() {
        tap(KeyEvent.VK_H);
        assertTrue(game.isHelpOpen());
        tap(KeyEvent.VK_H);
        assertFalse(game.isHelpOpen());
    }
}
