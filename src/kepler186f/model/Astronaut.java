package kepler186f.model;

public class Astronaut {

    public static final int SIZE = 32;
    public static final int STEP = 32;

    private final String name;
    private int x;
    private int y;

    public Astronaut(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public void move(Direction direction) {
        switch (direction) {
            case UP -> y -= STEP;
            case DOWN -> y += STEP;
            case LEFT -> x -= STEP;
            case RIGHT -> x += STEP;
        }
        // L'astronauta non deve uscire dal mondo
        x = Math.max(0, Math.min(x, Game.WIDTH - SIZE));
        y = Math.max(0, Math.min(y, Game.HEIGHT - SIZE));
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
}
