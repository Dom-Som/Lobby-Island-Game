package org.example.psp.gameFiles;

public class Enemy {
    private int health = 3;
    private final int strength = 1;

    public int getHealth() { return health; }
    public void takeDamage(int dmg) { health -= dmg; }
    public boolean isAlive() { return health > 0; }
    public int getStrength() { return strength; }

}