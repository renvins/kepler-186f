package kepler186f.model;

public class Game {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;

    private GameState state = GameState.HOME;
    private int players = 1;
    private final Location location = Location.landingSite();
    private final Astronaut neon = new Astronaut("Neon", WIDTH / 2 - 60, HEIGHT / 2);
    private final Astronaut xenon = new Astronaut("Xenon", WIDTH / 2 + 30, HEIGHT / 2);

    public void selectPlayers(int n) {
        if (state == GameState.HOME && (n == 1 || n == 2)) {
            players = n;
        }
    }

    public void start() {
        state = GameState.PLAYING;
    }

    public void moveNeon(Direction direction) {
        if (state == GameState.PLAYING) {
            neon.move(direction, location);
        }
    }

    public void moveXenon(Direction direction) {
        if (state == GameState.PLAYING && players == 2) {
            xenon.move(direction, location);
        }
    }

    public GameState getState() {
        return state;
    }

    public int getPlayers() {
        return players;
    }

    public Astronaut getNeon() {
        return neon;
    }

    public Astronaut getXenon() {
        return xenon;
    }

    public Location getLocation() {
        return location;
    }
}
