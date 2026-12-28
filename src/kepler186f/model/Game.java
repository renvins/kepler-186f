package kepler186f.model;

import java.util.List;

public class Game {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    // Distanza tra Neon e Xenon quando arrivano in un luogo
    public static final int PARTNER_GAP = 80;

    private GameState state = new HomeState();
    private int players = 1;
    private boolean plateauOpen = false;
    private final World world = new World();
    private final Elio elio = new Elio();
    private Location location = world.get(World.LANDING_SITE);
    private final Astronaut neon = new Astronaut("Neon", WIDTH / 2 - 60, HEIGHT / 2);
    private final Astronaut xenon = new Astronaut("Xenon", WIDTH / 2 + 30, HEIGHT / 2);

    // I comandi passano allo stato, che decide cosa fare
    public void selectPlayers(int n) {
        state.selectPlayers(this, n);
    }

    public void start() {
        state.start(this);
    }

    public void toggleHelp() {
        state.toggleHelp(this);
    }

    public void moveNeon(Direction direction) {
        state.moveNeon(this, direction);
    }

    public void moveXenon(Direction direction) {
        state.moveXenon(this, direction);
    }

    public void actNeon() {
        state.actNeon(this);
    }

    public void actXenon() {
        state.actXenon(this);
    }

    // Chiamato a ogni giro del ciclo di gioco
    public void tick() {
        state.tick(this);
    }

    // Sblocca il passaggio per l'altopiano quando la cella energetica è installata
    public void openPlateau() {
        plateauOpen = true;
    }

    public void addMessageListener(MessageListener listener) {
        elio.addListener(listener);
    }

    // I metodi senza public li usano solo gli stati
    void setState(GameState state) {
        this.state = state;
    }

    void setPlayers(int players) {
        this.players = players;
    }

    void tickElio() {
        elio.tick();
    }

    void consumeOxygen() {
        for (Astronaut astronaut : getAstronauts()) {
            if (astronaut.isFainted()) {
                continue;
            }
            astronaut.getOxygen().tick();
            if (astronaut.isFainted()) {
                elio.say(astronaut.getName() + " è svenuto: ha finito l'ossigeno.");
            }
        }
    }

    // L'astronauta agisce sulla cosa più vicina
    void act(Astronaut astronaut) {
        if (astronaut.isFainted()) {
            return;
        }
        Interactable thing = location.closestTo(astronaut);
        if (thing == null) {
            elio.say("Qui vicino non c'è niente da raccogliere.");
            return;
        }
        elio.say(thing.use(astronaut));
        if (getShuttle().isInstalled(Item.ENERGY_CELL)) {
            openPlateau();
        }
    }

    void checkExits() {
        for (Exit exit : location.getExits()) {
            boolean neonOn = exit.contains(neon);
            boolean xenonOn = players == 2 && exit.contains(xenon);
            if (!neonOn && !xenonOn) {
                continue;
            }
            if (exit.getTarget().equals(World.PLATEAU) && !plateauOpen) {
                stopBefore(exit, neon);
                stopBefore(exit, xenon);
                elio.say("Le rocce bloccano il passaggio. Non ho ancora captato nessun segnale dall'altopiano.");
            } else if (players == 1 || (neonOn && xenonOn)) {
                travel(exit);
                return;
            } else {
                elio.say("Aspetta il compagno all'uscita: si parte insieme.");
            }
        }
    }

    // Le rocce stanno sul bordo destro: chi le tocca resta alla loro sinistra
    private void stopBefore(Exit exit, Astronaut astronaut) {
        if (exit.contains(astronaut)) {
            astronaut.moveTo(exit.getX() - Astronaut.SIZE, astronaut.getY());
        }
    }

    private void travel(Exit exit) {
        elio.beQuiet();
        location = world.get(exit.getTarget());
        neon.moveTo(exit.getArrivalX(), exit.getArrivalY());
        xenon.moveTo(exit.getArrivalX(), exit.getArrivalY() + PARTNER_GAP);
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

    // Chi sta giocando: solo Neon, oppure Neon e Xenon
    public List<Astronaut> getAstronauts() {
        return players == 2 ? List.of(neon, xenon) : List.of(neon);
    }

    public Shuttle getShuttle() {
        return world.getShuttle();
    }

    public Location getLocation() {
        return location;
    }

    public String getMessage() {
        return elio.getMessage();
    }

    public boolean isHome() {
        return state.isHome();
    }

    public boolean isBriefing() {
        return state.isBriefing();
    }

    public boolean isHelpOpen() {
        return state.isHelpOpen();
    }

    public boolean isPlateauOpen() {
        return plateauOpen;
    }
}
