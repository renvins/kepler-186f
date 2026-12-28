package kepler186f.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ElioTest {

    private final Elio elio = new Elio();

    @Test
    void startsSilent() {
        assertNull(elio.getMessage());
    }

    @Test
    void saysAMessage() {
        elio.say("Ciao");
        assertEquals("Ciao", elio.getMessage());
    }

    @Test
    void messageStaysForAWhile() {
        elio.say("Ciao");
        for (int i = 0; i < Elio.DURATION - 1; i++) {
            elio.tick();
        }
        assertEquals("Ciao", elio.getMessage());
    }

    @Test
    void messageDisappearsAfterAWhile() {
        elio.say("Ciao");
        for (int i = 0; i < Elio.DURATION; i++) {
            elio.tick();
        }
        assertNull(elio.getMessage());
    }

    @Test
    void aNewMessageReplacesTheOldOne() {
        elio.say("Primo");
        elio.say("Secondo");
        assertEquals("Secondo", elio.getMessage());
    }

    @Test
    void notifiesEveryListener() {
        List<String> first = new ArrayList<>();
        List<String> second = new ArrayList<>();
        elio.addListener(first::add);
        elio.addListener(second::add);
        elio.say("Ciao");
        assertEquals(List.of("Ciao"), first);
        assertEquals(List.of("Ciao"), second);
    }

    @Test
    void doesNotNotifyTheSameMessageTwice() {
        List<String> received = new ArrayList<>();
        elio.addListener(received::add);
        elio.say("Ciao");
        elio.say("Ciao");
        assertEquals(List.of("Ciao"), received);
    }

    @Test
    void notifiesWhenTheMessageDisappears() {
        List<String> received = new ArrayList<>();
        elio.say("Ciao");
        elio.addListener(received::add);
        for (int i = 0; i < Elio.DURATION; i++) {
            elio.tick();
        }
        assertEquals(1, received.size());
        assertNull(received.get(0));
    }

    @Test
    void theBriefingExplainsWhatHappened() {
        String text = String.join(" ", Elio.briefing(1));
        assertTrue(text.contains("cella energetica"));
        assertTrue(text.contains("antenna"));
        assertTrue(text.contains("refrigerante"));
    }

    @Test
    void theBriefingShowsTheControlsOfWhoIsPlaying() {
        String solo = String.join(" ", Elio.briefing(1));
        String coop = String.join(" ", Elio.briefing(2));
        assertTrue(solo.contains("Neon"));
        assertFalse(solo.contains("Xenon"));
        assertTrue(coop.contains("Neon"));
        assertTrue(coop.contains("Xenon"));
    }
}
