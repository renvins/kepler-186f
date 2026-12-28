package kepler186f.model;

import java.util.EnumSet;
import java.util.Set;

// La Barium: qui si installano i pezzi e si porta il campione
public class Shuttle extends Interactable {

    public static final int PARTS = 3;

    private final Set<Item> installed = EnumSet.noneOf(Item.class);
    private boolean containerInHold = true;
    private boolean sampleOnBoard = false;

    public Shuttle(Rock hull) {
        super(hull.getX(), hull.getY(), hull.getWidth(), hull.getHeight());
    }

    // Una cosa alla volta: prima i pezzi, poi il campione, poi il contenitore
    @Override
    public String use(Astronaut astronaut) {
        Inventory inventory = astronaut.getInventory();
        for (Item item : inventory.getItems()) {
            if (item.isPart()) {
                return install(item, inventory);
            }
        }
        if (inventory.contains(Item.RED_SAMPLE)) {
            inventory.remove(Item.RED_SAMPLE);
            sampleOnBoard = true;
            return "Il campione rosso è a bordo.";
        }
        if (containerInHold) {
            containerInHold = false;
            inventory.add(Item.EMPTY_CONTAINER);
            return "Preso il contenitore vuoto dalla stiva. Si riempie al Lago Specchio.";
        }
        if (getInstalledParts() == PARTS) {
            return "I tre pezzi sono installati.";
        }
        return "Qui si installano i pezzi della navetta. Pezzi installati: " + getInstalledParts() + " su " + PARTS + ".";
    }

    private String install(Item part, Inventory inventory) {
        inventory.remove(part);
        installed.add(part);
        if (part == Item.ENERGY_CELL) {
            return "Cella installata! Capto un segnale dall'altopiano: ora il passaggio nella grotta è libero.";
        }
        return "Installato: " + part.getName() + ". Pezzi installati: " + getInstalledParts() + " su " + PARTS + ".";
    }

    public boolean isInstalled(Item part) {
        return installed.contains(part);
    }

    public int getInstalledParts() {
        return installed.size();
    }

    public boolean isSampleOnBoard() {
        return sampleOnBoard;
    }
}
