package kepler186f.model;

import java.util.List;

public class Location {

    private final String name;
    private final List<Rock> rocks;

    public Location(String name, List<Rock> rocks) {
        this.name = name;
        this.rocks = rocks;
    }

    public static Location landingSite() {
        return new Location("Sito di atterraggio", List.of(
                new Rock(200, 150, 120, 80),
                new Rock(950, 120, 100, 140),
                new Rock(300, 500, 160, 70),
                new Rock(880, 480, 140, 90),
                new Rock(600, 600, 80, 60)
        ));
    }

    public boolean isFree(int x, int y, int size) {
        for (Rock rock : rocks) {
            if (rock.overlaps(x, y, size)) {
                return false;
            }
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public List<Rock> getRocks() {
        return rocks;
    }
}
