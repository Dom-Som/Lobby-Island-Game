package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public class EmptyTile extends Tile {
    @Override
    public String onPlayerEnter(Player player) {
        return "Moved to an empty sector.";
    }
}

