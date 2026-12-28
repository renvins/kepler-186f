package kepler186f.model;

// L'aiuto aperto: il gioco e' in pausa. Chiudendolo si torna allo stato di prima
public class HelpState implements GameState {

    private final GameState previous;

    public HelpState(GameState previous) {
        this.previous = previous;
    }

    @Override
    public void toggleHelp(Game game) {
        game.setState(previous);
    }

    @Override
    public boolean isHome() {
        return previous.isHome();
    }

    @Override
    public boolean isBriefing() {
        return previous.isBriefing();
    }

    @Override
    public boolean isHelpOpen() {
        return true;
    }
}
