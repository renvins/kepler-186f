package kepler186f;

import kepler186f.controller.KeyboardController;
import kepler186f.model.Game;
import kepler186f.view.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Game game = new Game();
            GamePanel panel = new GamePanel(game);
            panel.addKeyListener(new KeyboardController(game));

            JFrame frame = new JFrame("Kepler-186f");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();
        });
    }
}
