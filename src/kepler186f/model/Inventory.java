package kepler186f.model;

import java.util.ArrayList;
import java.util.List;

// Quello che porta con sé un astronauta
public class Inventory {

    private final List<Item> items = new ArrayList<>();

    public void add(Item item) {
        items.add(item);
    }

    public void remove(Item item) {
        items.remove(item);
    }

    public boolean contains(Item item) {
        return items.contains(item);
    }

    // Una copia, così da fuori non si può cambiare l'inventario
    public List<Item> getItems() {
        return List.copyOf(items);
    }
}
