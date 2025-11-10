package org.example.psp.gameFiles;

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
                grid[y][x] = new Tile(TileType.EMPTY);
            }
        }
        grid[0][0] = new Tile(TileType.START);
        grid[0][0].setVisible(true);
        grid[0][0].discover();

        placeRandomTiles(TileType.TRAP, (width * height) / 10);
        placeRandomTiles(TileType.ENEMY, (width * height) / 12);
        placeRandomTiles(TileType.LOOT,  (width * height) / 14);
        placeRandomTiles(TileType.WALL,  (width * height) / 8);

        grid[height - 1][width - 1] = new Tile(TileType.TREASURE);
    }

    private void placeRandomTiles(TileType type, int count) {
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);

            if ((x == 0 && y == 0) || (x == width - 1 && y == height - 1))
                continue;

            Tile tile = grid[y][x];

            if (tile.getTileType() == TileType.EMPTY) {
                tile.setType(type);

                if (type == TileType.LOOT) {
                    int rand = random.nextInt(3);
                    switch (rand) {
                        case 0 -> tile.setItem(new Item("Sword"));
                        case 1 -> tile.setItem(new Item("Shield"));
                        case 2 -> tile.setItem(new Item("Health Potion"));
                    }
                }
            }
        }
    }


    public void removeTileIfSteppedOn(int x, int y) {
        TileType type = grid[y][x].getTileType();
        if (type == TileType.TRAP || type == TileType.ENEMY || type == TileType.LOOT || type == TileType.TREASURE) {
            grid[y][x].setType(TileType.EMPTY);
        }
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
        placeRandomTiles(TileType.TRAP, (width * height) / 10);
        placeRandomTiles(TileType.ENEMY, (width * height) / 12);
    }

    public boolean isLoot(int x, int y) {
        return grid[y][x].getTileType() == TileType.LOOT;
    }

    public boolean isTrap(int x, int y) {
        return grid[y][x].getTileType() == TileType.TRAP;
    }

    public boolean isTreasure(int x, int y) {
        return grid[y][x].getTileType() == TileType.TREASURE;
    }

    public boolean isEnemy(int x, int y) {
        return grid[y][x].getTileType() == TileType.ENEMY;
    }
}
