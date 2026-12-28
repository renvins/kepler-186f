package kepler186f.model;

public class Astronaut {

    public static final int SIZE = 32;
    public static final int STEP = 4;
    // Con il contenitore pieno si cammina più piano
    public static final int HEAVY_STEP = 2;

    private final String name;
    private int x;
    private int y;
    // Da che parte guarda: serve a disegnarlo
    private Direction facing = Direction.DOWN;
    private final Inventory inventory = new Inventory();
    private final Oxygen oxygen = new Oxygen();

    public Astronaut(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public void move(Direction direction, Location location) {
        if (isFainted()) {
            return;
        }
        facing = direction;
        int step = inventory.contains(Item.FULL_CONTAINER) ? HEAVY_STEP : STEP;
        int newX = x;
        int newY = y;
        switch (direction) {
            case UP -> newY -= step;
            case DOWN -> newY += step;
            case LEFT -> newX -= step;
            case RIGHT -> newX += step;
        }
        // L'astronauta non deve uscire dal mondo
        newX = Math.max(0, Math.min(newX, Game.WIDTH - SIZE));
        newY = Math.max(0, Math.min(newY, Game.HEIGHT - SIZE));
        // Se davanti c'è una roccia resta fermo
        if (location.isFree(newX, newY, SIZE)) {
            x = newX;
            y = newY;
        }
    }

    // Mette l'astronauta in un punto preciso, per esempio quando cambia luogo
    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Direction getFacing() {
        return facing;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Oxygen getOxygen() {
        return oxygen;
    }

    // Senza ossigeno l'astronauta sviene
    public boolean isFainted() {
        return oxygen.isEmpty();
    }
}
