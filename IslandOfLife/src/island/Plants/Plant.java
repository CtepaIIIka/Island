package island.Plants;

import island.Island;

public abstract class Plant {
    private String name;
    private int health;
    private int size;
    private int row;
    private int col;
    private boolean alive;

    public Plant(String name, int health, int size) {
        this.name = name;
        this.health = health;
        this.size = size;
        this.alive = true;
    }

    public abstract void act(Island island); // Абстрактный метод для действия растения

    public void die() {
        alive = false;
        System.out.println(name + " died.");
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }
}