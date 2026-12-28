package kepler186f.model;

// Un oggetto per terra, da raccogliere
public class DroppedItem extends Interactable {

    private final Item item;
    private boolean pickedUp = false;

    public DroppedItem(Item item, int x, int y) {
        super(x, y, SIZE, SIZE);
        this.item = item;
    }

    @Override
    public String use(Astronaut astronaut) {
        astronaut.getInventory().add(item);
        pickedUp = true;
        return "Raccolto: " + item.getName() + ". Da portare alla Barium.";
    }

    @Override
    public boolean isAvailable() {
        return !pickedUp;
    }

    public Item getItem() {
        return item;
    }
}
