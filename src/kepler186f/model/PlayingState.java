package kepler186f.model;

// La partita: i personaggi si muovono e il tempo scorre
public class PlayingState implements GameState {

    @Override
    public void toggleHelp(Game game) {
        game.setState(new HelpState(this));
    }

    @Override
    public void moveNeon(Game game, Direction direction) {
        game.getNeon().move(direction, game.getLocation());
    }

    @Override
    public void moveXenon(Game game, Direction direction) {
        if (game.getPlayers() == 2) {
            game.getXenon().move(direction, game.getLocation());
        }
    }

    @Override
    public void actNeon(Game game) {
        game.act(game.getNeon());
    }

    @Override
    public void actXenon(Game game) {
        if (game.getPlayers() == 2) {
            game.act(game.getXenon());
        }
    }

    @Override
    public void tick(Game game) {
        game.tickElio();
        game.consumeOxygen();
        game.checkExits();
    }
}
