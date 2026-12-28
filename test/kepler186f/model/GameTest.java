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
        Game game = playing(1);
        int x = game.getNeon().getX();
        game.moveNeon(Direction.RIGHT);
        assertEquals(x + Astronaut.STEP, game.getNeon().getX());
    }

    @Test
    void xenonMovesWithTwoPlayers() {
        Game game = playing(2);
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x - Astronaut.STEP, game.getXenon().getX());
    }

    @Test
    void xenonDoesNotMoveWithOnePlayer() {
        Game game = playing(1);
        int x = game.getXenon().getX();
        game.moveXenon(Direction.LEFT);
        assertEquals(x, game.getXenon().getX());
    }

    // Partita gia' iniziata con 1 o 2 giocatori
    private Game playing(int players) {
        Game game = new Game();
        game.selectPlayers(players);
        game.start();
        // Il secondo Invio chiude il messaggio iniziale di Elio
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

    // Porta Neon nella foresta, accanto alla cella energetica
    private void goToTheEnergyCell(Game game) {
        game.getNeon().moveTo(0, 344);
        game.tick();
        nextTo(game.getNeon(), World.ENERGY_CELL_X, World.ENERGY_CELL_Y);
    }

    private void nextTo(Astronaut astronaut, int x, int y) {
        astronaut.moveTo(x, y + Interactable.SIZE);
    }

    private void goToTheBarium(Astronaut astronaut) {
        astronaut.moveTo(620, 260);
    }

    @Test
    void neonPicksUpTheItemNextToHim() {
        Game game = playing(1);
        goToTheEnergyCell(game);
        game.actNeon();
        assertTrue(game.getNeon().getInventory().contains(Item.ENERGY_CELL));
        assertTrue(game.getMessage().contains("cella"));
    }

    @Test
    void xenonHasHisOwnInventory() {
        Game game = playing(2);
        goToTheBarium(game.getXenon());
        game.actXenon();
        assertTrue(game.getXenon().getInventory().contains(Item.EMPTY_CONTAINER));
        assertTrue(game.getNeon().getInventory().getItems().isEmpty());
    }

    @Test
    void xenonCannotActWithOnePlayer() {
        Game game = playing(1);
        goToTheBarium(game.getXenon());
        game.actXenon();
        assertTrue(game.getXenon().getInventory().getItems().isEmpty());
    }

    @Test
    void elioSaysWhenThereIsNothingToPickUp() {
        Game game = playing(1);
        game.getNeon().moveTo(100, 600);
        game.actNeon();
        assertTrue(game.getMessage().contains("niente"));
    }

    @Test
    void installingTheEnergyCellOpensThePlateau() {
        Game game = playing(1);
        goToTheEnergyCell(game);
        game.actNeon();
        goRight(game);
        goToTheBarium(game.getNeon());
        assertFalse(game.isPlateauOpen());
        game.actNeon();
        assertTrue(game.isPlateauOpen());
        assertEquals(1, game.getShuttle().getInstalledParts());
    }

    @Test
    void theOtherPartsDoNotOpenThePlateau() {
        Game game = playing(1);
        game.getNeon().getInventory().add(Item.ANTENNA);
        goToTheBarium(game.getNeon());
        game.actNeon();
        assertFalse(game.isPlateauOpen());
    }

    @Test
    void theSampleGoesFromTheForestToTheBarium() {
        Game game = playing(1);
        game.getNeon().moveTo(0, 344);
        game.tick();
        nextTo(game.getNeon(), World.SAMPLE_X, World.SAMPLE_Y);
        game.actNeon();
        assertTrue(game.getNeon().getInventory().contains(Item.RED_SAMPLE));
        goRight(game);
        goToTheBarium(game.getNeon());
        game.actNeon();
        assertTrue(game.getShuttle().isSampleOnBoard());
    }

    @Test
    void theOxygenGoesDownWhilePlaying() {
        Game game = playing(2);
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT; i++) {
            game.tick();
        }
        assertEquals(Oxygen.MAX - 1, game.getNeon().getOxygen().getLevel());
        assertEquals(Oxygen.MAX - 1, game.getXenon().getOxygen().getLevel());
    }

    @Test
    void theOxygenDoesNotGoDownWhileHelpIsOpen() {
        Game game = playing(1);
        game.toggleHelp();
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT; i++) {
            game.tick();
        }
        assertEquals(Oxygen.MAX, game.getNeon().getOxygen().getLevel());
    }

    @Test
    void elioSaysWhenAnAstronautFaints() {
        Game game = playing(1);
        game.getNeon().getOxygen().consume(Oxygen.MAX - 1);
        for (int i = 0; i < Oxygen.TICKS_PER_UNIT; i++) {
            game.tick();
        }
        assertTrue(game.getNeon().isFainted());
        assertTrue(game.getMessage().contains("svenuto"));
    }

    @Test
    void aFaintedAstronautCannotAct() {
        Game game = playing(1);
        goToTheBarium(game.getNeon());
        game.getNeon().getOxygen().consume(Oxygen.MAX);
        game.actNeon();
        assertTrue(game.getNeon().getInventory().getItems().isEmpty());
    }

    // La partita di questo sprint dall'inizio alla fine: tre pezzi e il campione
    @Test
    void theBariumCanBeFullyRepaired() {
        Game game = playing(1);
        Astronaut neon = game.getNeon();
        goToTheBarium(neon);
        game.actNeon();
        goToTheEnergyCell(game);
        game.actNeon();
        nextTo(neon, World.SAMPLE_X, World.SAMPLE_Y);
        game.actNeon();
        goRight(game);
        goToTheBarium(neon);
        game.actNeon();
        game.actNeon();
        goRight(game);
        neon.moveTo(380, 344);
        game.actNeon();
        goRight(game);
        goRight(game);
        assertEquals(World.PLATEAU, game.getLocation().getName());
        nextTo(neon, World.ANTENNA_X, World.ANTENNA_Y);
        game.actNeon();
        for (int i = 0; i < 3; i++) {
            neon.moveTo(0, 344);
            game.tick();
        }
        assertEquals(World.LANDING_SITE, game.getLocation().getName());
        goToTheBarium(neon);
        game.actNeon();
        game.actNeon();
        assertEquals(Shuttle.PARTS, game.getShuttle().getInstalledParts());
        assertTrue(game.getShuttle().isSampleOnBoard());
    }
}
