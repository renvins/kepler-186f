package kepler186f.controller;

import kepler186f.model.Direction;
import kepler186f.model.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class KeyboardController extends KeyAdapter {

    private final Game game;
    // Tasti tenuti premuti in questo momento
    private final Set<Integer> pressedKeys = new HashSet<>();

    public KeyboardController(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        press(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
        release(e.getKeyCode());
    }

    public void press(int keyCode) {
        // Se il tasto è già premuto non si ripete l'azione
        if (!pressedKeys.add(keyCode)) {
            return;
        }
        switch (keyCode) {
            case KeyEvent.VK_ENTER -> {
                // Prima l'azione: così l'Invio che inizia la partita non fa agire anche Xenon
                game.actXenon();
                game.start();
            }
            case KeyEvent.VK_E -> game.actNeon();
            case KeyEvent.VK_1 -> game.selectPlayers(1);
            case KeyEvent.VK_2 -> game.selectPlayers(2);
            case KeyEvent.VK_H -> game.toggleHelp();
        }
    }

    public void release(int keyCode) {
        pressedKeys.remove(keyCode);
    }

    // Chiamato a ogni giro del timer: muove chi ha il tasto premuto
    public void update() {
        if (pressedKeys.contains(KeyEvent.VK_W)) game.moveNeon(Direction.UP);
        if (pressedKeys.contains(KeyEvent.VK_S)) game.moveNeon(Direction.DOWN);
        if (pressedKeys.contains(KeyEvent.VK_A)) game.moveNeon(Direction.LEFT);
        if (pressedKeys.contains(KeyEvent.VK_D)) game.moveNeon(Direction.RIGHT);

        if (pressedKeys.contains(KeyEvent.VK_UP)) game.moveXenon(Direction.UP);
        if (pressedKeys.contains(KeyEvent.VK_DOWN)) game.moveXenon(Direction.DOWN);
        if (pressedKeys.contains(KeyEvent.VK_LEFT)) game.moveXenon(Direction.LEFT);
        if (pressedKeys.contains(KeyEvent.VK_RIGHT)) game.moveXenon(Direction.RIGHT);
    }
}
