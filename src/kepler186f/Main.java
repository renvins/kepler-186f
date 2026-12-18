package kepler186f;

import kepler186f.controller.KeyboardController;
import kepler186f.model.Game;
import kepler186f.view.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Game game = new Game();
            GamePanel panel = new GamePanel(game);
            KeyboardController controller = new KeyboardController(game);
            panel.addKeyListener(controller);

            JFrame frame = new JFrame("Kepler-186f");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();

            // Ciclo di gioco: circa 60 volte al secondo muove e ridisegna
            new Timer(16, e -> {
                controller.update();
                game.tick();
                panel.repaint();
            }).start();
        });
    }
}
