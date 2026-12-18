package kepler186f.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Elio {

    // Un messaggio resta circa 3 secondi (180 giri da 16 ms)
    public static final int DURATION = 180;

    private String message;
    private int ticksLeft;
    private final List<MessageListener> listeners = new ArrayList<>();

    public void addListener(MessageListener listener) {
        listeners.add(listener);
    }

    public void say(String text) {
        ticksLeft = DURATION;
        setMessage(text);
    }

    public void beQuiet() {
        ticksLeft = 0;
        setMessage(null);
    }

    public void tick() {
        if (ticksLeft > 0) {
            ticksLeft--;
            if (ticksLeft == 0) {
                beQuiet();
            }
        }
    }

    // Avvisa chi ascolta, ma solo se il messaggio e' davvero cambiato
    private void setMessage(String newMessage) {
        if (Objects.equals(message, newMessage)) {
            return;
        }
        message = newMessage;
        for (MessageListener listener : listeners) {
            listener.messageChanged(message);
        }
    }

    public String getMessage() {
        return message;
    }
}
