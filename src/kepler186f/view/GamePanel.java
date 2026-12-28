package kepler186f.view;

import kepler186f.model.Astronaut;
import kepler186f.model.Elio;
import kepler186f.model.Exit;
import kepler186f.model.Game;
import kepler186f.model.Interactable;
import kepler186f.model.Location;
import kepler186f.model.MessageListener;
import kepler186f.model.World;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Map;

public class GamePanel extends JPanel implements MessageListener {

    private final Game game;
    private final AstronautSprite neonSprite = new AstronautSprite("neon");
    private final AstronautSprite xenonSprite = new AstronautSprite("xenon");
    private final ItemSprites itemSprites = new ItemSprites();
    private final Hud hud = new Hud(itemSprites);
    private final BufferedImage home = Images.load("home");
    // I massi che chiudono il passaggio per l'altopiano
    private final BufferedImage boulders = Images.load("boulders");
    // La sonda Seed-1 sull'altopiano
    private final BufferedImage probe = Images.load("probe");
    private final Map<String, BufferedImage> backgrounds = Map.of(
            World.LANDING_SITE, Images.load("landing-site"),
            World.FOREST, Images.load("forest"),
            World.LAKE, Images.load("lake"),
            World.CAVE, Images.load("cave"),
            World.PLATEAU, Images.load("plateau"));
    private String message;

    public GamePanel(Game game) {
        this.game = game;
        game.addMessageListener(this);
        setPreferredSize(new Dimension(Game.WIDTH, Game.HEIGHT));
        setFocusable(true);
    }

    // Elio avvisa quando il messaggio cambia
    @Override
    public void messageChanged(String message) {
        this.message = message;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (game.isHome()) {
            drawHome(g);
        } else {
            drawLocation(g);
            drawAstronauts(g);
            hud.draw(g, game);
            drawMessage(g);
        }
        if (game.isBriefing()) {
            drawBriefing(g);
        }
        if (game.isHelpOpen()) {
            drawHelp(g);
        }
    }

    private void drawHome(Graphics g) {
        g.drawImage(home, 0, 0, Game.WIDTH, Game.HEIGHT, null);
        g.setFont(new Font("SansSerif", Font.BOLD, 30));
        g.setColor(game.getPlayers() == 1 ? Color.WHITE : Color.GRAY);
        drawCentered(g, "1 giocatore", 300);
        g.setColor(game.getPlayers() == 2 ? Color.WHITE : Color.GRAY);
        drawCentered(g, "2 giocatori", 345);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        drawCentered(g, "Premi 1 o 2 per scegliere, Invio per giocare, H per l'aiuto", 420);
    }

    private void drawLocation(Graphics g) {
        Location location = game.getLocation();
        g.drawImage(backgrounds.get(location.getName()), 0, 0, Game.WIDTH, Game.HEIGHT, null);

        for (Exit exit : location.getExits()) {
            if (exit.getTarget().equals(World.PLATEAU) && !game.isPlateauOpen()) {
                g.drawImage(boulders, exit.getX() - 10, exit.getY() - 8,
                        boulders.getWidth() * 2, boulders.getHeight() * 2, null);
            }
        }

        if (location.getName().equals(World.PLATEAU)) {
            g.drawImage(probe, World.PROBE.getX(), World.PROBE.getY(),
                    World.PROBE.getWidth(), World.PROBE.getHeight(), null);
        }
        for (Interactable thing : location.getInteractables()) {
            itemSprites.draw(g, thing);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        drawCentered(g, location.getName(), 34);
    }

    // Chi sta piu' in basso e' piu' vicino, quindi si disegna per ultimo
    private void drawAstronauts(Graphics g) {
        if (game.getPlayers() == 1) {
            drawAstronaut(g, neonSprite, game.getNeon(), "E");
        } else if (game.getNeon().getY() <= game.getXenon().getY()) {
            drawAstronaut(g, neonSprite, game.getNeon(), "E");
            drawAstronaut(g, xenonSprite, game.getXenon(), "Invio");
        } else {
            drawAstronaut(g, xenonSprite, game.getXenon(), "Invio");
            drawAstronaut(g, neonSprite, game.getNeon(), "E");
        }
    }

    // Vicino a qualcosa da usare, accanto al nome compare il tasto azione
    private void drawAstronaut(Graphics g, AstronautSprite sprite, Astronaut astronaut, String actionKey) {
        sprite.draw(g, astronaut);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        String label = astronaut.getName();
        if (!astronaut.isFainted() && game.getLocation().closestTo(astronaut) != null) {
            label += " [" + actionKey + "]";
        }
        int x = astronaut.getX() + (Astronaut.SIZE - g.getFontMetrics().stringWidth(label)) / 2;
        g.drawString(label, x, astronaut.getY() - 30);
    }

    // Il messaggio di Elio compare in una striscia in basso
    private void drawMessage(Graphics g) {
        if (message == null) {
            return;
        }
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, Game.HEIGHT - 60, Game.WIDTH, 60);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        g.drawString("Elio: " + message, 20, Game.HEIGHT - 24);
    }

    private void drawBriefing(Graphics g) {
        g.setColor(new Color(0, 0, 0, 210));
        g.fillRect(0, 0, Game.WIDTH, Game.HEIGHT);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 36));
        drawCentered(g, "Messaggio di Elio", 150);
        g.setFont(new Font("SansSerif", Font.PLAIN, 22));
        int y = 230;
        for (String line : Elio.briefing(game.getPlayers())) {
            drawCentered(g, line, y);
            y += 40;
        }
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        drawCentered(g, "Premi Invio per iniziare", y + 30);
    }

    private void drawHelp(Graphics g) {
        g.setColor(new Color(0, 0, 0, 210));
        g.fillRect(0, 0, Game.WIDTH, Game.HEIGHT);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 36));
        drawCentered(g, "Aiuto", 150);
        g.setFont(new Font("SansSerif", Font.PLAIN, 22));
        drawCentered(g, "Neon (giocatore 1): W A S D per muoversi, E per agire", 230);
        drawCentered(g, "Xenon (giocatore 2): frecce per muoversi, Invio per agire", 270);
        drawCentered(g, "Nella home: 1 o 2 per scegliere i giocatori, Invio per iniziare", 310);
        drawCentered(g, "In due si cambia luogo quando tutti e due sono sull'uscita", 350);
        drawCentered(g, "Agire: raccogliere, usare una pianta, riempire il contenitore, installare", 390);
        drawCentered(g, "H: apri e chiudi l'aiuto (intanto il gioco è in pausa)", 430);
    }

    private void drawCentered(Graphics g, String text, int y) {
        int x = (Game.WIDTH - g.getFontMetrics().stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}
