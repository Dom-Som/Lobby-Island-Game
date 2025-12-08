package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public class WallTile extends Tile {
    @Override
    public String onPlayerEnter(Player player) {
        return "You can't move through walls!";
    }
}

