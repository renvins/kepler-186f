package kepler186f.model;

public class Game {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;

    private GameState state = GameState.HOME;
    private final Astronaut neon = new Astronaut("Neon", (WIDTH - Astronaut.SIZE) / 2, (HEIGHT - Astronaut.SIZE) / 2);

    public void start() {
        state = GameState.PLAYING;
    }

    public void moveNeon(Direction direction) {
        if (state == GameState.PLAYING) {
            neon.move(direction);
        }
    }

    public GameState getState() {
        return state;
    }

    public Astronaut getNeon() {
        return neon;
    }
}
