package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public class EnemyTile extends Tile {
        private static final int DAMAGE = 2;

        @Override
        public String onPlayerEnter(Player player) {
            player.takeDamage(DAMAGE);
            return "You hit a trap! Health: " + player.getHealth();
        }
    }
