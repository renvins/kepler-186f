package kepler186f.model;

import java.util.List;

public class Location {

    private final String name;
    private final List<Rock> rocks;
    private final List<Exit> exits;

    public Location(String name, List<Rock> rocks) {
        this(name, rocks, List.of());
    }

    public Location(String name, List<Rock> rocks, List<Exit> exits) {
        this.name = name;
        this.rocks = rocks;
        this.exits = exits;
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

    public List<Exit> getExits() {
        return exits;
    }
}
