package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;
import org.example.psp.gameFiles.GameMap;

public class TreasureTile extends Tile {

    private boolean taken = false;
    private final GameMap map;


    public TreasureTile(GameMap map) {
        super();
        this.map = map;
    }

    @Override
    public String onPlayerEnter(Player player) {
        if (!taken) {
            taken = true;
            map.spawnTraps();
            return "You found the treasure! Now get back to the start!";
        } else {
            return "You already took the treasure. Go back to start!";
        }
    }

    public boolean isTaken() {
        return taken;
    }
}
