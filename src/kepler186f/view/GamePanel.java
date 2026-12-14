package kepler186f.view;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import kepler186f.model.GameState;
import kepler186f.model.Rock;

import javax.swing.JPanel;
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
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (game.getState() == GameState.HOME) {
            drawHome(g);
        } else {
            drawLocation(g);
            drawAstronaut(g, game.getNeon(), Color.CYAN);
            if (game.getPlayers() == 2) {
                drawAstronaut(g, game.getXenon(), Color.MAGENTA);
            }
        }
    }

    private void drawHome(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 48));
        drawCentered(g, "Kepler-186f", Game.HEIGHT / 2 - 80);

        g.setFont(new Font("SansSerif", Font.PLAIN, 28));
        g.setColor(game.getPlayers() == 1 ? Color.YELLOW : Color.GRAY);
        drawCentered(g, "1 giocatore", Game.HEIGHT / 2);
        g.setColor(game.getPlayers() == 2 ? Color.YELLOW : Color.GRAY);
        drawCentered(g, "2 giocatori", Game.HEIGHT / 2 + 40);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        drawCentered(g, "Premi 1 o 2 per scegliere, Invio per giocare", Game.HEIGHT / 2 + 110);
    }

    private void drawLocation(Graphics g) {
        g.setColor(Color.GRAY);
        for (Rock rock : game.getLocation().getRocks()) {
            g.fillRect(rock.getX(), rock.getY(), rock.getWidth(), rock.getHeight());
        }
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString(game.getLocation().getName(), 10, 24);
    }

    private void drawAstronaut(Graphics g, Astronaut astronaut, Color color) {
        g.setColor(color);
        g.fillRect(astronaut.getX(), astronaut.getY(), Astronaut.SIZE, Astronaut.SIZE);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString(astronaut.getName(), astronaut.getX(), astronaut.getY() - 6);
    }

    private void drawCentered(Graphics g, String text, int y) {
        int x = (Game.WIDTH - g.getFontMetrics().stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}
