package kepler186f.model;

// L'acqua del lago: riempie il contenitore
public class Lake extends Interactable {

    public Lake(Rock water) {
        super(water.getX(), water.getY(), water.getWidth(), water.getHeight());
    }

    @Override
    public String use(Astronaut astronaut) {
        Inventory inventory = astronaut.getInventory();
        if (inventory.contains(Item.FULL_CONTAINER)) {
            return "Il contenitore è già pieno: portalo alla Barium.";
        }
        if (!inventory.contains(Item.EMPTY_CONTAINER)) {
            return "Per prendere l'acqua serve il contenitore: è nella stiva della Barium.";
        }
        inventory.remove(Item.EMPTY_CONTAINER);
        inventory.add(Item.FULL_CONTAINER);
        return "Contenitore pieno. È pesante: " + astronaut.getName() + " cammina più piano.";
    }
}
