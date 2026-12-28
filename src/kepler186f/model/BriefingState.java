package kepler186f.model;

// Il messaggio iniziale di Elio: il gioco inizia quando si chiude
public class BriefingState implements GameState {

    @Override
    public void start(Game game) {
        game.setState(new PlayingState());
    }

    @Override
    public void toggleHelp(Game game) {
        game.setState(new HelpState(this));
    }

    @Override
    public boolean isBriefing() {
        return true;
    }
}
