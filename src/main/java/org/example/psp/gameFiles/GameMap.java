package org.example.psp.gameFiles;

import org.example.psp.tileFiles.*;

import java.util.Random;

public class GameMap {
    private final int width;
    private final int height;
    private final Tile[][] grid;
    private final Random random = new Random();

    public GameMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Tile[height][width];
        generate();
    }

    private void generate() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = new EmptyTile();
            }
        }

        grid[0][0] = new StartTile();
        grid[0][0].setVisible(true);
        grid[0][0].discover();

        placeRandomTiles("Trap", (width * height) / 10);
        placeRandomTiles("Loot", (width * height) / 14);
        placeRandomTiles("Wall", (width * height) / 8);
        placeRandomTiles("Enemy", (width * height) / 12); // enemy spawn

        grid[height - 1][width - 1] = new TreasureTile(this);

    }

    private void placeRandomTiles(String type, int count) {
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);

            if ((x == 0 && y == 0) || (x == width - 1 && y == height - 1))
                continue;

            if (grid[y][x] instanceof EmptyTile) {
                grid[y][x] = createTile(type);
            }
        }
    }

    private Tile createTile(String type) {
        return switch (type) {
            case "Trap" -> new TrapTile();
            case "Wall" -> new WallTile();
            case "Loot" -> {
                int rand = random.nextInt(3);
                Item item;
                switch (rand) {
                    case 0 -> item = new Item("Sword");
                    case 1 -> item = new Item("Shield");
                    default -> item = new Item("Health Potion");
                }
                yield new LootTile(item);
            }
            case "Enemy" -> new EnemyTile();
            default -> new EmptyTile();
        };
    }

    public Tile getTile(int x, int y) {
        return grid[y][x];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void spawnTraps() {
        placeRandomTiles("Trap", (width * height) / 10);
        placeRandomTiles("Loot", (width * height) / 14);
        placeRandomTiles("Enemy", (width * height) / 12);
    }

    public void removeTileIfSteppedOn(int x, int y) {
        Tile tile = grid[y][x];
        if (tile instanceof TrapTile || tile instanceof LootTile || tile instanceof EnemyTile || tile instanceof TreasureTile) {
            grid[y][x] = new EmptyTile();
        }
    }
}
