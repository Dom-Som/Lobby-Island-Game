package org.example.psp.gameFiles;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Player {
    private final String name;
    private int health = 5;
    private int x = 0;
    private int y = 0;
    private int strength = 1;
    private int shield = 0;
    private List<Item> inventory;

    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addItem(Item item) {
        inventory.add(item);

        switch (item.getName().toLowerCase()) {
            case "sword" -> {
                strength += 1;
                System.out.println("Picked up a Sword! Strength increased to " + strength);
            }
            case "shield" -> {
                shield += 2;
                System.out.println("Picked up a Shield! Shield increased to " + shield);
            }
            case "health potion" -> {
                System.out.println("Picked up a Health Potion!");
            }
            default -> System.out.println("Picked up " + item.getName());
        }
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public boolean consumeItem(String itemName) {
        Iterator<Item> iterator = inventory.iterator();
        while (iterator.hasNext()) {
            Item item = iterator.next();
            if (item.getName().equalsIgnoreCase(itemName)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public void moveTo(int newX, int newY) {
        x = newX;
        y = newY;
    }

    public void takeDamage(int damage) {
        if (shield > 0) {
            shield -= damage;
            if (shield <= 0) {
                boolean removed = consumeItem("Shield");
                shield = Math.max(0, shield);
            }
        } else {
            health -= damage;
        }
    }

    public void takeHealth(int amount) {
        health += amount;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int getHealth() { return health; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getStrength() { return strength; }
    public void setStrength(int strength) { this.strength = strength; }
    public int getShield() { return shield; }
    public void setShield(int shield) { this.shield = shield; }

    public void increaseShield(int amount) {
        shield += amount;
    }
}
