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

    // Il messaggio iniziale: cosa è successo, cosa fare e i comandi di chi gioca
    public static List<String> briefing(int players) {
        List<String> lines = new ArrayList<>(List.of(
                "Un brillamento ha fatto cadere la Barium su Kepler-186f.",
                "Si sono rotte tre cose: la cella energetica, l'antenna e la riserva di refrigerante.",
                "Missione: installare i tre pezzi sulla Barium e portare a bordo un campione rosso.",
                "La cella energetica è caduta nella Foresta Cremisi, a sinistra.",
                "Attenzione all'ossigeno: le piante respiranti della foresta ne ridanno un po'.",
                "Neon: W A S D per muoversi, E per agire"));
        if (players == 2) {
            lines.add("Xenon: frecce per muoversi, Invio per agire");
        }
        return lines;
    }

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
