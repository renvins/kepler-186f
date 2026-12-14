package kepler186f.model;

public class Rock {

    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Rock(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Vero se un quadrato di lato size in (ax, ay) si sovrappone alla roccia
    public boolean overlaps(int ax, int ay, int size) {
        return ax < x + width && ax + size > x
                && ay < y + height && ay + size > y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
