package kepler186f.view;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import kepler186f.model.GameState;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

public class GamePanel extends JPanel {

    private final Game game;

    public GamePanel(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Game.WIDTH, Game.HEIGHT));
        setBackground(new Color(40, 10, 20));
        setFocusable(true);
        // Ridisegna circa 60 volte al secondo
        new Timer(16, e -> repaint()).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (game.getState() == GameState.HOME) {
            drawHome(g);
        } else {
            drawNeon(g);
        }
    }

    private void drawHome(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        drawCentered(g, "Kepler-186f", Game.HEIGHT / 2 - 40);
        g.setFont(new Font("SansSerif", Font.PLAIN, 24));
        drawCentered(g, "Premi Invio per giocare", Game.HEIGHT / 2 + 20);
    }

    private void drawNeon(Graphics g) {
        Astronaut neon = game.getNeon();
        g.setColor(Color.CYAN);
        g.fillRect(neon.getX(), neon.getY(), Astronaut.SIZE, Astronaut.SIZE);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString(neon.getName(), neon.getX(), neon.getY() - 6);
    }

    private void drawCentered(Graphics g, String text, int y) {
        int x = (Game.WIDTH - g.getFontMetrics().stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}
