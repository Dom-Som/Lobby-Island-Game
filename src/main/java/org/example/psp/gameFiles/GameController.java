package org.example.psp.gameFiles;


public class GameController {

    private GameMap map;
    private Player player;
    private boolean foundTreasure = false;
    private boolean fogEnabled = true;
    private final int width;
    private final int height;
    private GameState gameState = GameState.RUNNING;
    private Enemy enemy;

    public GameController(int width, int height) {
        this.width = width;
        this.height = height;
        resetGame();
    }

    public Player getPlayer() {
        return player;
    }

    public GameMap getMap() {
        return map;
    }

    public boolean isFogEnabled() {
        return fogEnabled;
    }

    public void toggleFog() {
        fogEnabled = !fogEnabled;
    }

    public void resetGame() {
        player = new Player("Explorer");
        map = new GameMap(width, height);
        foundTreasure = false;
        fogEnabled = true;
        gameState = GameState.RUNNING;
        updateVisibility();
    }

    public int playerAttack(Enemy enemy) {
        int damage = player.getStrength();
        enemy.takeDamage(damage);
        return damage;
    }

    public int enemyAttackPlayer(Enemy enemy) {
        int damage = enemy.getStrength() - player.getShield();
        if (damage < 0) damage = 0;
        player.takeDamage(damage);
        return damage;
    }

    public void playerDefend() {
        player.increaseShield(1);
    }

    public String movePlayer(int dx, int dy) {
        if (gameState != GameState.RUNNING) {
            return "The game is over!";
        }

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        if (newX < 0 || newY < 0 || newX >= map.getWidth() || newY >= map.getHeight()) {
            return "You can't go that way!";
        }

        Tile target = map.getTile(newX, newY);

        if (target.getTileType() == TileType.WALL) {
            return "You can't move through walls!";
        }

        player.moveTo(newX, newY);

        if (map.isTrap(newX, newY)) {
            player.takeDamage(1);
            map.removeTileIfSteppedOn(newX, newY);
            if (!player.isAlive()) gameState = GameState.GAME_OVER;
            return "You hit a trap! Health: " + player.getHealth();
        }

        if (map.isEnemy(newX, newY)) {
            player.takeDamage(2);
            map.removeTileIfSteppedOn(newX, newY);
            if (!player.isAlive()) {
                gameState = GameState.GAME_OVER;
                return "An enemy defeated you!";
            }
            return "An enemy attacked you! Health: " + player.getHealth();
        }

        if (map.isLoot(newX, newY)) {
            Tile lootTile = map.getTile(newX, newY);
            Item item = lootTile.getItem();

            if (item != null) {
                player.addItem(item);
            } else {
                player.addItem(new Item("Coin"));
            }

            map.removeTileIfSteppedOn(newX, newY);
            return "You collected " + (item != null ? item.getName() : "loot") + "!";
        }

        // Treasure logic
        if (map.isTreasure(newX, newY) && !foundTreasure) {
            foundTreasure = true;
            map.removeTileIfSteppedOn(newX, newY);
            map.spawnTraps();
            return "You found the treasure! Now get back to the start!";
        }

        // Victory condition
        if (foundTreasure && player.getX() == 0 && player.getY() == 0) {
            gameState = GameState.VICTORY;
            return "You returned with the treasure!";
        }

        return "Moved to (" + newX + ", " + newY + ")";
    }

    public boolean isGameOver() {
        return !player.isAlive();
    }

    public boolean isVictory() {
        return foundTreasure && player.getX() == 0 && player.getY() == 0;
    }

    public void updateVisibility() {
        if (!fogEnabled) {
            for (int y = 0; y < map.getHeight(); y++) {
                for (int x = 0; x < map.getWidth(); x++) {
                    map.getTile(x, y).setVisible(true);
                }
            }
            return;
        }

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                Tile tile = map.getTile(x, y);
                if (tile.getTileType() == TileType.START ||
                        tile.getTileType() == TileType.TREASURE ||
                        tile.getTileType() == TileType.WALL) {
                    tile.setVisible(true);
                } else {
                    tile.setVisible(false);
                }
            }
        }

        int px = player.getX();
        int py = player.getY();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int nx = px + dx;
                int ny = py + dy;
                if (nx >= 0 && ny >= 0 && nx < map.getWidth() && ny < map.getHeight()) {
                    Tile tile = map.getTile(nx, ny);
                    if (tile.getTileType() != TileType.START &&
                            tile.getTileType() != TileType.TREASURE &&
                            tile.getTileType() != TileType.WALL) {
                        tile.setVisible(true);
                    }
                }
            }
        }
    }
}
