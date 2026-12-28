package kepler186f.view;

import kepler186f.model.Astronaut;
import kepler186f.model.Game;
import kepler186f.model.Interactable;
import kepler186f.model.Item;
import kepler186f.model.Oxygen;
import kepler186f.model.Shuttle;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

// Le informazioni in alto: ossigeno e inventario di ognuno, stato della Barium
public class Hud {

    private static final int WIDTH = 270;
    private static final int HEIGHT = 84;
    private static final int MARGIN = 16;
    private static final int BAR_WIDTH = 150;
    private static final int BAR_HEIGHT = 14;
    // Sotto questa soglia la barra diventa rossa
    private static final int LOW_OXYGEN = 25;
    private static final Color PANEL = new Color(0, 0, 0, 150);
    private static final Color NEON_COLOR = new Color(70, 215, 235);
    private static final Color XENON_COLOR = new Color(235, 90, 200);
    private static final Color LOW_COLOR = new Color(230, 60, 60);

    private final ItemSprites sprites;

    public Hud(ItemSprites sprites) {
        this.sprites = sprites;
    }

    public void draw(Graphics g, Game game) {
        drawAstronaut(g, game.getNeon(), NEON_COLOR, MARGIN);
        if (game.getPlayers() == 2) {
            drawAstronaut(g, game.getXenon(), XENON_COLOR, Game.WIDTH - WIDTH - MARGIN);
        }
        drawMission(g, game);
    }

    private void drawAstronaut(Graphics g, Astronaut astronaut, Color color, int x) {
        g.setColor(PANEL);
        g.fillRect(x, MARGIN, WIDTH, HEIGHT);

        int level = astronaut.getOxygen().getLevel();
        int barX = x + 70;
        int barY = MARGIN + 13;
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.setColor(color);
        g.drawString(astronaut.getName(), x + 12, MARGIN + 26);
        g.setColor(Color.DARK_GRAY);
        g.fillRect(barX, barY, BAR_WIDTH, BAR_HEIGHT);
        g.setColor(level <= LOW_OXYGEN ? LOW_COLOR : color);
        g.fillRect(barX, barY, BAR_WIDTH * level / Oxygen.MAX, BAR_HEIGHT);
        g.setColor(Color.WHITE);
        g.drawString(String.valueOf(level), barX + BAR_WIDTH + 10, MARGIN + 26);

        int itemX = x + 12;
        for (Item item : astronaut.getInventory().getItems()) {
            sprites.drawItem(g, item, itemX, MARGIN + 42);
            itemX += Interactable.SIZE + 10;
        }
    }

    private void drawMission(Graphics g, Game game) {
        Shuttle shuttle = game.getShuttle();
        String text = "Pezzi installati: " + shuttle.getInstalledParts() + " su " + Shuttle.PARTS
                + "   Campione: " + (shuttle.isSampleOnBoard() ? "a bordo" : "da trovare");
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        int width = g.getFontMetrics().stringWidth(text);
        int x = (Game.WIDTH - width) / 2;
        g.setColor(PANEL);
        g.fillRect(x - 14, MARGIN + 28, width + 28, 28);
        g.setColor(Color.WHITE);
        g.drawString(text, x, MARGIN + 48);
    }
}
