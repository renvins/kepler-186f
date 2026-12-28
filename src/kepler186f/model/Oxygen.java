package kepler186f.model;

// L'ossigeno nella tuta di un astronauta
public class Oxygen {

    public static final int MAX = 100;
    // Scende di 1 circa ogni 2 secondi (120 giri da 16 ms)
    public static final int TICKS_PER_UNIT = 120;

    private int level = MAX;
    private int ticks = 0;

    public void tick() {
        ticks++;
        if (ticks == TICKS_PER_UNIT) {
            ticks = 0;
            consume(1);
        }
    }

    public void consume(int amount) {
        level = Math.max(0, level - amount);
    }

    public void refill(int amount) {
        level = Math.min(MAX, level + amount);
    }

    public int getLevel() {
        return level;
    }

    public boolean isFull() {
        return level == MAX;
    }

    public boolean isEmpty() {
        return level == 0;
    }
}
