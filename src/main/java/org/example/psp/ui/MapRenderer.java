package org.example.psp.ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import org.example.psp.gameFiles.*;

import java.util.EnumMap;
import java.util.Map;

public class MapRenderer {

    private final GridPane gridPane;
    private final int tileSize;
    private final Map<TileType, String> tileImagePaths;

    public MapRenderer(GridPane gridPane, int tileSize) {
        this.gridPane = gridPane;
        this.tileSize = tileSize;

        tileImagePaths = new EnumMap<>(TileType.class);
        tileImagePaths.put(TileType.EMPTY, "/images/grass.png");
        tileImagePaths.put(TileType.WALL, "/images/wall.png");
        tileImagePaths.put(TileType.TREASURE, "/images/treasure.png");
        tileImagePaths.put(TileType.TRAP, "/images/trap.png");
        tileImagePaths.put(TileType.ENEMY, "/images/enemy.png");
        tileImagePaths.put(TileType.LOOT, "/images/loot.png");
        tileImagePaths.put(TileType.START, "/images/start.png");
    }

    public void render(GameMap map, Player player) {
        gridPane.getChildren().clear();

        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWidth(); x++) {
                Tile tile = map.getTile(x, y);
                ImageView img;

                if (x == player.getX() && y == player.getY()) {
                    img = new ImageView(new Image(getClass().getResourceAsStream("/images/player.png")));
                } else if (!tile.isVisible()) {
                    img = new ImageView(new Image(getClass().getResourceAsStream(tileImagePaths.get(TileType.EMPTY))));
                } else {
                    String path = tileImagePaths.get(tile.getTileType());
                    img = new ImageView(new Image(getClass().getResourceAsStream(path)));
                }

                img.setFitWidth(tileSize);
                img.setFitHeight(tileSize);
                gridPane.add(img, x, y);
            }
        }
    }
}
