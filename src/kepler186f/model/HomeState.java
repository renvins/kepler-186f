package kepler186f.model;

// La home: si scelgono i giocatori, poi Elio spiega la missione
public class HomeState implements GameState {

    @Override
    public void selectPlayers(Game game, int n) {
        if (n == 1 || n == 2) {
            game.setPlayers(n);
        }
    }

    @Override
    public void start(Game game) {
        game.setState(new BriefingState());
    }

    @Override
    public void toggleHelp(Game game) {
        game.setState(new HelpState(this));
    }

    @Override
    public boolean isHome() {
        return true;
    }
}
