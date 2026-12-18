package kepler186f.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameTest {

    @Test
    void opensOnTheHome() {
        Game game = new Game();
        assertTrue(game.isHome());
    }

    @Test
    void startBeginsTheGame() {
        Game game = new Game();
        game.start();
        assertFalse(game.isHome());
    }

    @Test
    void onePlayerByDefault() {
        Game game = new Game();
        assertEquals(1, game.getPlayers());
    }

    @Test
    void chooseTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(2);
        assertEquals(2, game.getPlayers());
    }

    @Test
    void onlyOneOrTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(3);
        assertEquals(1, game.getPlayers());
    }

    @Test
    void cannotChangePlayersDuringTheGame() {
        Game game = new Game();
        game.start();
        game.selectPlayers(2);
        assertEquals(1, game.getPlayers());
    }

    @Test
    void startsOnTheLandingSite() {
        Game game = new Game();
        assertEquals("Sito di atterraggio", game.getLocation().getName());
    }

    @Test
    void astronautsStartOnFreeGround() {
        Game game = new Game();
        Location site = game.getLocation();
        assertTrue(site.isFree(game.getNeon().getX(), game.getNeon().getY(), Astronaut.SIZE));
        assertTrue(site.isFree(game.getXenon().getX(), game.getXenon().getY(), Astronaut.SIZE));
    }

    @Test
    void neonDoesNotMoveOnTheHome() {
        Game game = new Game();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x, game.getNeon().getX());
    }

    @Test
    void neonMovesDuringTheGame() {
        Game game = new Game();
        game.start();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x + Astronaut.STEP, game.getNeon().getX());
    }

    @Test
    void xenonMovesWithTwoPlayers() {
        Game game = new Game();
        game.selectPlayers(2);
        game.start();
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x - Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void xenonDoesNotMoveWithOnePlayer() {
        Game game = new Game();
        game.start();
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x, game.getXenon().getX());
    }

    // Partita gia' iniziata con 1 o 2 giocatori
    private Game playing(int players) {
        Game game = new Game();
        game.selectPlayers(players);
        game.start();
        return game;
    }

    // Da solo: Neon va sull'uscita di destra e il gioco fa un giro
    private void goRight(Game game) {
        game.getNeon().moveTo(Game.WIDTH - Astronaut.SIZE, 344);
        game.tick();
    }

    @Test
    void soloPlayerLeavesAlone() {
        Game game = playing(1);
        goRight(game);
        assertEquals(World.LAKE, game.getLocation().getName());
    }

    @Test
    void leavingByTheLeftArrivesOnTheRightSide() {
        Game game = playing(1);
        game.getNeon().moveTo(0, 344);
        game.tick();
        assertEquals(World.FOREST, game.getLocation().getName());
        assertTrue(game.getNeon().getX() > Game.WIDTH / 2);
    }

    @Test
    void coopPlayersLeaveTogether() {
        Game game = playing(2);
        game.getNeon().moveTo(Game.WIDTH - Astronaut.SIZE, 300);
        game.getXenon().moveTo(Game.WIDTH - Astronaut.SIZE, 380);
        game.tick();
        assertEquals(World.LAKE, game.getLocation().getName());
    }

    @Test
    void coopPlayerWaitsForThePartner() {
        Game game = playing(2);
        game.getNeon().moveTo(Game.WIDTH - Astronaut.SIZE, 344);
        game.tick();
        assertEquals(World.LANDING_SITE, game.getLocation().getName());
        assertTrue(game.getMessage().contains("compagno"));
    }

    @Test
    void partnersArriveNextToEachOther() {
        Game game = playing(2);
        game.getNeon().moveTo(Game.WIDTH - Astronaut.SIZE, 300);
        game.getXenon().moveTo(Game.WIDTH - Astronaut.SIZE, 380);
        game.tick();
        assertEquals(game.getNeon().getX(), game.getXenon().getX());
        assertEquals(game.getNeon().getY() + Game.PARTNER_GAP, game.getXenon().getY());
    }

    @Test
    void plateauIsBlockedAtTheStart() {
        Game game = playing(1);
        goRight(game);
        goRight(game);
        assertEquals(World.CAVE, game.getLocation().getName());
        goRight(game);
        assertEquals(World.CAVE, game.getLocation().getName());
        assertFalse(game.isPlateauOpen());
        assertTrue(game.getMessage().contains("rocce"));
    }

    @Test
    void plateauCanBeReachedOnceOpen() {
        Game game = playing(1);
        game.openPlateau();
        goRight(game);
        goRight(game);
        goRight(game);
        assertEquals(World.PLATEAU, game.getLocation().getName());
    }

    @Test
    void helpOpensAndCloses() {
        Game game = playing(1);
        game.toggleHelp();
        assertTrue(game.isHelpOpen());
        game.toggleHelp();
        assertFalse(game.isHelpOpen());
    }

    @Test
    void theGameIsPausedWhileHelpIsOpen() {
        Game game = playing(1);
        game.toggleHelp();
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x, game.getNeon().getX());
        goRight(game);
        assertEquals(World.LANDING_SITE, game.getLocation().getName());
    }

    @Test
    void whoListensReceivesTheMessagesOfTheGame() {
        Game game = playing(2);
        List<String> received = new ArrayList<>();
        game.addMessageListener(received::add);
        goRight(game);
        assertEquals(1, received.size());
        assertTrue(received.get(0).contains("compagno"));
    }

    @Test
    void theWaitMessageDisappearsWhenLeaving() {
        Game game = playing(2);
        goRight(game);
        game.getXenon().moveTo(Game.WIDTH - Astronaut.SIZE, 400);
        game.tick();
        assertEquals(World.LAKE, game.getLocation().getName());
        assertNull(game.getMessage());
    }

    @Test
    void theRocksStopTheAstronautBeforeThePlateau() {
        Game game = playing(1);
        goRight(game);
        goRight(game);
        goRight(game);
        Exit exit = game.getLocation().getExits().get(1);
        assertFalse(exit.contains(game.getNeon()));
    }
}
