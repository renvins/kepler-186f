package kepler186f.controller;

import kepler186f.model.Direction;
import kepler186f.model.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyboardController extends KeyAdapter {

    private final Game game;

    public KeyboardController(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        handleKey(e.getKeyCode());
    }

    public void handleKey(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_ENTER -> game.start();
            case KeyEvent.VK_W -> game.moveNeon(Direction.UP);
            case KeyEvent.VK_S -> game.moveNeon(Direction.DOWN);
            case KeyEvent.VK_A -> game.moveNeon(Direction.LEFT);
            case KeyEvent.VK_D -> game.moveNeon(Direction.RIGHT);
        }
    }
}
