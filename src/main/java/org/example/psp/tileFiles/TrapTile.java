package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public class TrapTile extends Tile {
    private static final int DAMAGE = 1;

    @Override
    public String onPlayerEnter(Player player) {
        player.takeDamage(DAMAGE);
        return "You hit a trap! Health: " + player.getHealth();
    }
}

