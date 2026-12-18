package kepler186f.model;

public class Exit {

    private final int x;
    private final int y;
    private final int width;
    private final int height;
    // Il luogo in cui porta l'uscita
    private final String target;
    // Dove compare Neon nel luogo di arrivo
    private final int arrivalX;
    private final int arrivalY;

    public Exit(int x, int y, int width, int height, String target, int arrivalX, int arrivalY) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.target = target;
        this.arrivalX = arrivalX;
        this.arrivalY = arrivalY;
    }

    // Vero se l'astronauta tocca l'uscita
    public boolean contains(Astronaut a) {
        return a.getX() < x + width && a.getX() + Astronaut.SIZE > x
                && a.getY() < y + height && a.getY() + Astronaut.SIZE > y;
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

    public String getTarget() {
        return target;
    }

    public int getArrivalX() {
        return arrivalX;
    }

    public int getArrivalY() {
        return arrivalY;
    }
}
