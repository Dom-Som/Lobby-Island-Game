package org.example.psp.tileFiles;

import org.example.psp.gameFiles.Player;

public abstract class Tile {
    protected boolean discovered = false;
    protected boolean visible = false;

    public boolean isDiscovered() { return discovered; }
    public void discover() { this.discovered = true; }

    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }


    public abstract String onPlayerEnter(Player player);
}

