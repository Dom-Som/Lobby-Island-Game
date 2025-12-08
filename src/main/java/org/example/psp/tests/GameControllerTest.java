package org.example.psp.tests;

import org.example.psp.gameFiles.GameController;
import org.example.psp.gameFiles.Player;
import org.example.psp.tileFiles.TreasureTile;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GameControllerTest {

    private GameController controller;

    @Before
    public void setUp() {
        controller = new GameController(5, 5);
    }

    @Test
    public void playerStartsAtZeroZero() {
        Player player = controller.getPlayer();
        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
    }

    @Test
    public void movingPlayerChangesPosition() {
        controller.movePlayer(1, 0);
        Player player = controller.getPlayer();
        assertEquals(1, player.getX());
        assertEquals(0, player.getY());
    }

    @Test
    public void cannotMoveOutsideMap() {
        String message = controller.movePlayer(-1, 0);
        assertEquals("You can't go that way!", message);
        Player player = controller.getPlayer();
        assertEquals(0, player.getX());
        assertEquals(0, player.getY());
    }

    @Test
    public void gameOverIfPlayerDies() {
        Player player = controller.getPlayer();
        player.takeDamage(100);
        controller.movePlayer(0, 0);
        assertTrue(controller.isGameOver());
    }

    @Test
    public void canTakeTreasure() {
        int[] coords = findTreasureCoordinates();
        assertNotNull(coords);

        controller.movePlayer(coords[0] - controller.getPlayer().getX(),
                coords[1] - controller.getPlayer().getY());

        TreasureTile treasureTile = (TreasureTile) controller.getMap().getTile(coords[0], coords[1]);
        assertTrue(treasureTile.isTaken());
    }

    @Test
    public void victoryWhenTreasureTakenAndReturnedToStart() {
        int[] coords = findTreasureCoordinates();
        controller.movePlayer(coords[0] - controller.getPlayer().getX(),
                coords[1] - controller.getPlayer().getY());

        TreasureTile treasureTile = (TreasureTile) controller.getMap().getTile(coords[0], coords[1]);
        assertTrue(treasureTile.isTaken());

        controller.movePlayer(-controller.getPlayer().getX(),
                -controller.getPlayer().getY());

        assertTrue(controller.isVictory());
    }

    private int[] findTreasureCoordinates() {
        for (int y = 0; y < controller.getMap().getHeight(); y++) {
            for (int x = 0; x < controller.getMap().getWidth(); x++) {
                if (controller.getMap().getTile(x, y) instanceof TreasureTile) {
                    return new int[]{x, y};
                }
            }
        }
        return null;
    }
}
