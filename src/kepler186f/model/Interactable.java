package kepler186f.model;

// Una cosa del mondo su cui si può agire con il tasto azione.
// Ogni sottoclasse decide che cosa succede in use.
public abstract class Interactable {

    // Lato degli oggetti piccoli
    public static final int SIZE = 32;
    // Quanto vicino bisogna essere per agire
    public static final int REACH = 40;

    private final int x;
    private final int y;
    private final int width;
    private final int height;

    protected Interactable(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Fa l'azione e restituisce il messaggio che dirà Elio
    public abstract String use(Astronaut astronaut);

    // Falso quando non serve più, per esempio un oggetto già raccolto
    public boolean isAvailable() {
        return true;
    }

    // Lo spazio vuoto tra la cosa e l'astronauta, 0 se si toccano
    public double distanceTo(Astronaut a) {
        int dx = Math.max(0, Math.max(x - (a.getX() + Astronaut.SIZE), a.getX() - (x + width)));
        int dy = Math.max(0, Math.max(y - (a.getY() + Astronaut.SIZE), a.getY() - (y + height)));
        return Math.hypot(dx, dy);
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
