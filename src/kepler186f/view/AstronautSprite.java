package kepler186f.view;

import kepler186f.model.Astronaut;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

// Disegna un astronauta prendendo il fotogramma giusto dalla sua immagine.
// L'immagine ha una riga per direzione (su, giu', sinistra, destra)
// e tre colonne: fermo, passo sinistro, passo destro.
public class AstronautSprite {

    private static final int FRAME_WIDTH = 20;
    private static final int FRAME_HEIGHT = 28;
    private static final int SCALE = 2;
    // Ogni quanti ridisegni cambia il fotogramma della camminata
    private static final int STEP_DURATION = 8;
    private static final int[] WALK = {1, 0, 2, 0};

    private final BufferedImage image;
    private int lastX;
    private int lastY;
    private int walkTime;

    public AstronautSprite(String imageName) {
        image = Images.load(imageName);
    }

    public void draw(Graphics g, Astronaut astronaut) {
        int column = nextColumn(astronaut);
        int row = astronaut.getFacing().ordinal();
        int width = FRAME_WIDTH * SCALE;
        int height = FRAME_HEIGHT * SCALE;
        // I piedi stanno in fondo al quadrato che l'astronauta occupa nel modello
        int x = astronaut.getX() + (Astronaut.SIZE - width) / 2;
        int y = astronaut.getY() + Astronaut.SIZE - height;
        int sourceX = column * FRAME_WIDTH;
        int sourceY = row * FRAME_HEIGHT;
        Graphics2D g2 = (Graphics2D) g.create();
        if (astronaut.isFainted()) {
            // Chi è svenuto è sdraiato a terra
            g2.rotate(Math.PI / 2, astronaut.getX() + Astronaut.SIZE / 2.0, astronaut.getY() + Astronaut.SIZE / 2.0);
        }
        g2.drawImage(image, x, y, x + width, y + height,
                sourceX, sourceY, sourceX + FRAME_WIDTH, sourceY + FRAME_HEIGHT, null);
        g2.dispose();
    }

    // Se si e' spostato dall'ultimo disegno cammina, altrimenti sta fermo
    private int nextColumn(Astronaut astronaut) {
        boolean walking = astronaut.getX() != lastX || astronaut.getY() != lastY;
        lastX = astronaut.getX();
        lastY = astronaut.getY();
        if (!walking) {
            walkTime = 0;
            return 0;
        }
        walkTime++;
        return WALK[walkTime / STEP_DURATION % WALK.length];
    }
}
