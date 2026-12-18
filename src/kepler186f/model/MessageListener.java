package kepler186f.model;

// Pattern Observer: chi vuole sapere quando cambia il messaggio di Elio
public interface MessageListener {

    // message e' null quando il messaggio sparisce
    void messageChanged(String message);
}
