package kepler186f.controller;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import kepler186f.model.Item;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KeyboardControllerTest {

    private final Game game = new Game();
    private final KeyboardController controller = new KeyboardController(game);

    // Preme e rilascia un tasto
    private void tap(int keyCode) {
        controller.press(keyCode);
        controller.release(keyCode);
    }

    // Il primo Invio parte dalla home, il secondo chiude il messaggio iniziale
    private void startPlaying() {
        tap(KeyEvent.VK_ENTER);
        tap(KeyEvent.VK_ENTER);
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
        startPlaying();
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
        startPlaying();
        int x = game.getNeon().getX();
        controller.press(KeyEvent.VK_D);
        controller.update();
        controller.update();
        assertEquals(x + 2 * Astronaut.STEP, game.getNeon().getX());
    }

    @Test
    void neonStopsWhenTheKeyIsReleased() {
        startPlaying();
        int x = game.getNeon().getX();
        tap(KeyEvent.VK_D);
        controller.update();
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void arrowsMoveXenon() {
        tap(KeyEvent.VK_2);
        startPlaying();
        int x = game.getXenon().getX();
        controller.press(KeyEvent.VK_RIGHT);
        controller.update();
        assertEquals(x + Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void arrowsDoNotMoveNeon() {
        tap(KeyEvent.VK_2);
        startPlaying();
        int x = game.getNeon().getX();
        controller.press(KeyEvent.VK_RIGHT);
        controller.update();
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void neonAndXenonMoveTogether() {
        tap(KeyEvent.VK_2);
        startPlaying();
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

    @Test
    void enterClosesTheBriefing() {
        tap(KeyEvent.VK_ENTER);
        assertTrue(game.isBriefing());
        tap(KeyEvent.VK_ENTER);
        assertFalse(game.isBriefing());
        // Lo stesso Invio non deve far agire anche Xenon
        assertNull(game.getMessage());
    }

    @Test
    void eIsTheActionKeyOfNeon() {
        startPlaying();
        game.getNeon().moveTo(620, 260);
        tap(KeyEvent.VK_E);
        assertTrue(game.getNeon().getInventory().contains(Item.EMPTY_CONTAINER));
    }

    @Test
    void enterIsTheActionKeyOfXenon() {
        tap(KeyEvent.VK_2);
        startPlaying();
        game.getXenon().moveTo(620, 260);
        tap(KeyEvent.VK_ENTER);
        assertTrue(game.getXenon().getInventory().contains(Item.EMPTY_CONTAINER));
    }

    @Test
    void holdingTheActionKeyActsOnlyOnce() {
        startPlaying();
        game.getNeon().getInventory().add(Item.ENERGY_CELL);
        game.getNeon().getInventory().add(Item.ANTENNA);
        game.getNeon().moveTo(620, 260);
        // Tenendo premuto un tasto, il sistema manda tante pressioni di fila
        controller.press(KeyEvent.VK_E);
        controller.press(KeyEvent.VK_E);
        assertEquals(1, game.getShuttle().getInstalledParts());
    }
}
