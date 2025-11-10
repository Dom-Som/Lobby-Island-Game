package org.example.psp.gameFiles;

public class Tile {
    private TileType type;
    private boolean discovered = false;
    private boolean visible = false;
    private Item item;

    public Tile(TileType type) {
        this.type = type;
    }



    public TileType getTileType() { return type; }
    public void setType(TileType type) { this.type = type; }

    public boolean isDiscovered() { return discovered; }
    public void discover() { this.discovered = true; }

    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }

    public void setItem(Item item) {
        this.item = item;
    }

    public Item getItem() {
        return item;
    }

    private Enemy enemy;
    public Enemy getEnemy() { return enemy; }
    public void setEnemy(Enemy e) { enemy = e; }

}
