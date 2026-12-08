package kepler186f.controller;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import kepler186f.model.GameState;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KeyboardControllerTest {

    @Test
    void enterStartsTheGame() {
        Game game = new Game();
        KeyboardController controller = new KeyboardController(game);
        controller.handleKey(KeyEvent.VK_ENTER);
        assertEquals(GameState.PLAYING, game.getState());
    }

    @Test
    void wasdMovesNeon() {
        Game game = new Game();
        KeyboardController controller = new KeyboardController(game);
        controller.handleKey(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        int y = game.getNeon().getY();

        controller.handleKey(KeyEvent.VK_D);
        assertEquals(x + Astronaut.STEP, game.getNeon().getX());
        controller.handleKey(KeyEvent.VK_A);
        assertEquals(x, game.getNeon().getX());
        controller.handleKey(KeyEvent.VK_S);
        assertEquals(y + Astronaut.STEP, game.getNeon().getY());
        controller.handleKey(KeyEvent.VK_W);
        assertEquals(y, game.getNeon().getY());
    }

    @Test
    void arrowsDoNotMoveNeon() {
        Game game = new Game();
        KeyboardController controller = new KeyboardController(game);
        controller.handleKey(KeyEvent.VK_ENTER);
        int x = game.getNeon().getX();
        controller.handleKey(KeyEvent.VK_RIGHT);
        assertEquals(x, game.getNeon().getX());
    }
}
