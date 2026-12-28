package kepler186f.view;

import kepler186f.model.BreathingPlant;
import kepler186f.model.DroppedItem;
import kepler186f.model.Interactable;
import kepler186f.model.Item;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Map;

// Disegna gli oggetti e le piante
public class ItemSprites {

    private final Map<Item, BufferedImage> items = Map.of(
            Item.ENERGY_CELL, Images.load("energy-cell"),
            Item.ANTENNA, Images.load("antenna"),
            Item.EMPTY_CONTAINER, Images.load("empty-container"),
            Item.FULL_CONTAINER, Images.load("full-container"),
            Item.RED_SAMPLE, Images.load("red-sample"));
    private final BufferedImage plant = Images.load("breathing-plant");
    private final BufferedImage usedPlant = Images.load("used-plant");

    // La Barium e il lago fanno già parte dello sfondo
    public void draw(Graphics g, Interactable thing) {
        if (thing instanceof DroppedItem dropped && dropped.isAvailable()) {
            drawItem(g, dropped.getItem(), thing.getX(), thing.getY());
        } else if (thing instanceof BreathingPlant) {
            BufferedImage image = thing.isAvailable() ? plant : usedPlant;
            g.drawImage(image, thing.getX(), thing.getY(), Interactable.SIZE, Interactable.SIZE, null);
        }
    }

    public void drawItem(Graphics g, Item item, int x, int y) {
        g.drawImage(items.get(item), x, y, Interactable.SIZE, Interactable.SIZE, null);
    }
}
