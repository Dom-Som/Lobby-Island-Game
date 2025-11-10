package org.example.psp.gameFiles;

public class Item {
    private final String name;
    private boolean collected;

    public Item(String name) {
        this.name = name;
        this.collected = false;
    }

    public String getName() {
        return name;
    }

    public boolean isCollected() {
        return collected;
    }

    public void collect() {
        collected = true;
    }
}
