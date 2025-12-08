package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public class StartTile extends Tile {
    @Override
    public String onPlayerEnter(Player player) {
        return "You are at the start!";
    }
}
