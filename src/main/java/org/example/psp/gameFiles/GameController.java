package org.example.psp.gameFiles;

import org.example.psp.tileFiles.*;

public class GameController {

    private GameMap map;
    private Player player;
    private boolean fogEnabled = true;
    private final int width;
    private final int height;
    private GameState gameState = GameState.RUNNING;
    private static final int START_X = 0;
    private static final int START_Y = 0;
    private static final int VISIBLE_RADIUS = 1;

    public GameController(int width, int height) {
        this.width = width;
        this.height = height;
        resetGame();
    }


    public Player getPlayer() { return player; }
    public GameMap getMap() { return map; }
    public void toggleFog() { fogEnabled = !fogEnabled; updateVisibility(); }

    public void resetGame() {
        player = new Player("Explorer");
        map = new GameMap(width, height);

        fogEnabled = true;
        gameState = GameState.RUNNING;

        updateVisibility();
    }
    public void restartGame() {
        resetGame();
    }
    public String movePlayer(int dx, int dy) {
        if (gameState != GameState.RUNNING)
            return "The game is over!";

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        if (!isInsideMap(newX, newY))
            return "You can't go that way!";

        Tile target = map.getTile(newX, newY);

        if (target instanceof WallTile)
            return "You can't move through walls!";

        player.moveTo(newX, newY);

        String message = target.onPlayerEnter(player);

        if (!(target instanceof StartTile || target instanceof WallTile || target instanceof TreasureTile)) {
            map.removeTileIfSteppedOn(newX, newY);
        }

        updateVisibility();

        checkVictory();
        checkDeath();

        return message;
    }

    private void checkDeath() {
        if (!player.isAlive())
            gameState = GameState.GAME_OVER;
    }

    private void checkVictory() {
        if (player.getX() != START_X || player.getY() != START_Y)
            return;

        if (!isTreasureTaken())
            return;

        gameState = GameState.VICTORY;
    }

    private boolean isTreasureTaken() {
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                Tile t = map.getTile(x, y);
                if (t instanceof TreasureTile treasure && treasure.isTaken())
                    return true;
            }
        }
        return false;
    }

    public boolean isGameOver() {
        return gameState == GameState.GAME_OVER;
    }

    public boolean isVictory() {
        return gameState == GameState.VICTORY;
    }

    private boolean isInsideMap(int x, int y) {
        return x >= 0 && y >= 0 && x < map.getWidth() && y < map.getHeight();
    }

    public void updateVisibility() {
        if (!fogEnabled) {
            revealAll();
            return;
        }

        hideAllExceptSpecial();

        int px = player.getX();
        int py = player.getY();

        for (int dx = -VISIBLE_RADIUS; dx <= VISIBLE_RADIUS; dx++) {
            for (int dy = -VISIBLE_RADIUS; dy <= VISIBLE_RADIUS; dy++) {
                int nx = px + dx;
                int ny = py + dy;

                if (isInsideMap(nx, ny))
                    map.getTile(nx, ny).setVisible(true);
            }
        }
    }

    private void revealAll() {
        for (int y = 0; y < map.getHeight(); y++)
            for (int x = 0; x < map.getWidth(); x++)
                map.getTile(x, y).setVisible(true);
    }

    private void hideAllExceptSpecial() {
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                Tile tile = map.getTile(x, y);

                if (tile instanceof StartTile ||
                        tile instanceof TreasureTile ||
                        tile instanceof WallTile) {

                    tile.setVisible(true);

                } else {
                    tile.setVisible(false);
                }
            }
        }
    }
}
