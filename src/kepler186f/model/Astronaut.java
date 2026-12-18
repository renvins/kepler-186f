package kepler186f.model;

public class Astronaut {

    public static final int SIZE = 32;
    public static final int STEP = 4;

    private final String name;
    private int x;
    private int y;
    // Da che parte guarda: serve a disegnarlo
    private Direction facing = Direction.DOWN;

    public Astronaut(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public void move(Direction direction, Location location) {
        facing = direction;
        int newX = x;
        int newY = y;
        switch (direction) {
            case UP -> newY -= STEP;
            case DOWN -> newY += STEP;
            case LEFT -> newX -= STEP;
            case RIGHT -> newX += STEP;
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
}
