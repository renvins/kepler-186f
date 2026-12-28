package kepler186f.model;

// Una pianta che ridà un po' di ossigeno, una volta sola
public class BreathingPlant extends Interactable {

    public static final int OXYGEN = 25;

    private boolean used = false;

    public BreathingPlant(int x, int y) {
        super(x, y, SIZE, SIZE);
    }

    @Override
    public String use(Astronaut astronaut) {
        if (astronaut.getOxygen().isFull()) {
            return "L'ossigeno è già al massimo: tieni la pianta per dopo.";
        }
        astronaut.getOxygen().refill(OXYGEN);
        used = true;
        return "La pianta ha dato ossigeno a " + astronaut.getName() + ".";
    }

    @Override
    public boolean isAvailable() {
        return !used;
    }
}
