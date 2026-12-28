package kepler186f.model;

// Gli oggetti che un astronauta può portare con sé
public enum Item {

    ENERGY_CELL("cella energetica", true),
    ANTENNA("antenna", true),
    EMPTY_CONTAINER("contenitore vuoto", false),
    // Il contenitore pieno d'acqua è il refrigerante
    FULL_CONTAINER("contenitore pieno", true),
    RED_SAMPLE("campione rosso", false);

    private final String name;
    // Vero se è un pezzo da installare sulla Barium
    private final boolean part;

    Item(String name, boolean part) {
        this.name = name;
        this.part = part;
    }

    public String getName() {
        return name;
    }

    public boolean isPart() {
        return part;
    }
}
