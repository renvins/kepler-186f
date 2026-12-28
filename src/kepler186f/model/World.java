package kepler186f.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class World {

    public static final String LANDING_SITE = "Sito di atterraggio";
    public static final String FOREST = "Foresta Cremisi";
    public static final String LAKE = "Lago Specchio";
    public static final String CAVE = "Grotta";
    public static final String PLATEAU = "Altopiano roccioso";

    // La navetta nel sito di atterraggio: blocca il passaggio come una roccia
    public static final Rock BARIUM = new Rock(540, 130, 200, 120);
    // L'acqua del Lago Specchio
    public static final Rock WATER = new Rock(420, 200, 440, 300);
    // La sonda Seed-1 sull'altopiano
    public static final Rock PROBE = new Rock(1040, 200, 96, 80);

    // Dove si trovano gli oggetti
    public static final int ENERGY_CELL_X = 110;
    public static final int ENERGY_CELL_Y = 380;
    public static final int SAMPLE_X = 560;
    public static final int SAMPLE_Y = 430;
    public static final int ANTENNA_X = 1072;
    public static final int ANTENNA_Y = 300;

    // Le uscite stanno sul bordo sinistro e destro, a meta' altezza
    private static final int EXIT_WIDTH = 40;
    private static final int EXIT_Y = 280;
    private static final int EXIT_HEIGHT = 160;
    // Chi arriva compare lontano dall'uscita, cosi' non torna subito indietro
    private static final int ARRIVAL_LEFT = 80;
    private static final int ARRIVAL_RIGHT = Game.WIDTH - 120;
    private static final int ARRIVAL_Y = 344;

    private final Map<String, Location> locations = new LinkedHashMap<>();
    private final Shuttle shuttle = new Shuttle(BARIUM);

    // Mappa: Foresta <- Sito di atterraggio -> Lago -> Grotta -> Altopiano
    public World() {
        add(new Location(LANDING_SITE, List.of(
                BARIUM,
                new Rock(200, 150, 120, 80),
                new Rock(950, 120, 100, 140),
                new Rock(300, 500, 160, 70),
                new Rock(880, 480, 140, 90),
                new Rock(600, 600, 80, 60)
        ), List.of(left(FOREST), right(LAKE)), List.of(shuttle)));

        add(new Location(FOREST, List.of(
                new Rock(200, 80, 100, 100),
                new Rock(450, 200, 90, 90),
                new Rock(300, 480, 120, 100),
                new Rock(700, 90, 100, 120),
                new Rock(850, 450, 110, 110),
                new Rock(600, 560, 80, 80)
        ), List.of(right(LANDING_SITE)), List.of(
                new DroppedItem(Item.ENERGY_CELL, ENERGY_CELL_X, ENERGY_CELL_Y),
                new DroppedItem(Item.RED_SAMPLE, SAMPLE_X, SAMPLE_Y),
                new BreathingPlant(1000, 160),
                new BreathingPlant(340, 330),
                new BreathingPlant(170, 600)
        )));

        // L'unico ostacolo del lago e' l'acqua
        add(new Location(LAKE, List.of(
                WATER
        ), List.of(left(LANDING_SITE), right(CAVE)), List.of(new Lake(WATER))));

        add(new Location(CAVE, List.of(
                new Rock(150, 120, 200, 100),
                new Rock(500, 80, 100, 160),
                new Rock(500, 480, 100, 160),
                new Rock(900, 150, 180, 90),
                new Rock(900, 480, 160, 100)
        ), List.of(left(LAKE), right(PLATEAU))));

        add(new Location(PLATEAU, List.of(
                PROBE,
                new Rock(300, 150, 120, 120),
                new Rock(600, 250, 80, 80),
                new Rock(800, 450, 150, 100)
        ), List.of(left(CAVE)), List.of(
                new DroppedItem(Item.ANTENNA, ANTENNA_X, ANTENNA_Y)
        )));
    }

    private void add(Location location) {
        locations.put(location.getName(), location);
    }

    // Uscita sul bordo sinistro: si arriva sul lato destro del luogo successivo
    private static Exit left(String target) {
        return new Exit(0, EXIT_Y, EXIT_WIDTH, EXIT_HEIGHT, target, ARRIVAL_RIGHT, ARRIVAL_Y);
    }

    // Uscita sul bordo destro: si arriva sul lato sinistro del luogo successivo
    private static Exit right(String target) {
        return new Exit(Game.WIDTH - EXIT_WIDTH, EXIT_Y, EXIT_WIDTH, EXIT_HEIGHT, target, ARRIVAL_LEFT, ARRIVAL_Y);
    }

    public Location get(String name) {
        return locations.get(name);
    }

    public Shuttle getShuttle() {
        return shuttle;
    }

    public Collection<Location> getLocations() {
        return locations.values();
    }
}
