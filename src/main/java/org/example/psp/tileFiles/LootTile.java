package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Item;
import org.example.psp.gameFiles.Player;

public class LootTile extends Tile {
    private final Item item;

    public LootTile(Item item) {
        this.item = item;
    }

    @Override
    public String onPlayerEnter(Player player) {
        player.addItem(item != null ? item : new Item("Coin"));
        return "You collected " + (item != null ? item.getName() : "loot") + "!";
    }
}
