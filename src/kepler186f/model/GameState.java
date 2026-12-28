package kepler186f.model;

// Pattern State: ogni stato decide cosa fanno i comandi.
// Se uno stato non usa un comando, il comando non fa niente.
public interface GameState {

    default void selectPlayers(Game game, int n) {
    }

    default void start(Game game) {
    }

    default void toggleHelp(Game game) {
    }

    default void moveNeon(Game game, Direction direction) {
    }

    default void moveXenon(Game game, Direction direction) {
    }

    default void actNeon(Game game) {
    }

    default void actXenon(Game game) {
    }

    default void tick(Game game) {
    }

    default boolean isHome() {
        return false;
    }

    default boolean isBriefing() {
        return false;
    }

    default boolean isHelpOpen() {
        return false;
    }
}
