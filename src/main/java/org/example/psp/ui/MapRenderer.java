package org.example.psp.ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import org.example.psp.gameFiles.GameMap;
import org.example.psp.gameFiles.Player;
import org.example.psp.tileFiles.*;

import java.util.HashMap;
import java.util.Map;

public class MapRenderer {

    private final GridPane gridPane;
    private final int tileSize;
    private final Map<Class<? extends Tile>, String> tileImagePaths;

    public MapRenderer(GridPane gridPane, int tileSize) {
        this.gridPane = gridPane;
        this.tileSize = tileSize;

        tileImagePaths = new HashMap<>();
        tileImagePaths.put(EmptyTile.class, "/images/grass.png");
        tileImagePaths.put(WallTile.class, "/images/wall.png");
        tileImagePaths.put(TreasureTile.class, "/images/treasure.png");
        tileImagePaths.put(TrapTile.class, "/images/trap.png");
        tileImagePaths.put(LootTile.class, "/images/loot.png");
        tileImagePaths.put(StartTile.class, "/images/start.png");
        tileImagePaths.put(EnemyTile.class, "/images/enemy.png");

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
                    img = new ImageView(new Image(getClass().getResourceAsStream("/images/grass.png")));
                } else {
                    String path = tileImagePaths.get(tile.getClass());
                    if (path == null) path = "/images/grass.png"; // fallback
                    img = new ImageView(new Image(getClass().getResourceAsStream(path)));
                }

                img.setFitWidth(tileSize);
                img.setFitHeight(tileSize);
                gridPane.add(img, x, y);
            }
        }
    }
}
