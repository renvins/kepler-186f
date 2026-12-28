package kepler186f.model;

import java.util.List;

public class Location {

    private final String name;
    private final List<Rock> rocks;
    private final List<Exit> exits;
    private final List<Interactable> interactables;

    public Location(String name, List<Rock> rocks) {
        this(name, rocks, List.of());
    }

    public Location(String name, List<Rock> rocks, List<Exit> exits) {
        this(name, rocks, exits, List.of());
    }

    public Location(String name, List<Rock> rocks, List<Exit> exits, List<Interactable> interactables) {
        this.name = name;
        this.rocks = rocks;
        this.exits = exits;
        this.interactables = interactables;
    }

    public boolean isFree(int x, int y, int size) {
        for (Rock rock : rocks) {
            if (rock.overlaps(x, y, size)) {
                return false;
            }
        }
        return true;
    }

    // La cosa più vicina su cui l'astronauta può agire, null se non c'è
    public Interactable closestTo(Astronaut astronaut) {
        Interactable closest = null;
        double min = Interactable.REACH;
        for (Interactable thing : interactables) {
            double distance = thing.distanceTo(astronaut);
            if (thing.isAvailable() && distance <= min) {
                closest = thing;
                min = distance;
            }
        }
        return closest;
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

    public List<Interactable> getInteractables() {
        return interactables;
    }
}
