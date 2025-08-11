package animal;

import island.Island;

import java.util.Random;

public abstract class Animal {
    private String name;
    private int health;
    private int energy;
    private int speed;
    private int maxAge;
    private double reproductionProbability;
    private int row;
    private int col;
    private boolean isAlive;

    public Animal(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        this.name = name;
        this.health = health;
        this.energy = energy;
        this.speed = speed;
        this.maxAge = maxAge;
        this.reproductionProbability = reproductionProbability;
        this.isAlive = true;
    }

    // Методы для получения доступа к приватным полям
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public int getSpeed() {
        return speed;
    }

    public int getMaxAge() {
        return maxAge;
    }

    public double getReproductionProbability() {
        return reproductionProbability;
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
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public int getMaxSpeed() {
        return speed;
    }


    public abstract void act(Island island);

    protected void move(Island island) {
        if (!isAlive()) return;

        Random random = new Random();
        int direction = random.nextInt(4); // 0 - вверх, 1 - вправо, 2 - вниз, 3 - влево
        int steps = random.nextInt(getMaxSpeed()) + 1; // Количество шагов

        int newRow = row;
        int newCol = col;

        switch (direction) {
            case 0:
                newRow = Math.max(0, row - steps);
                break;
            case 1:
                newCol = Math.min(island.getCols() - 1, col + steps);
                break;
            case 2:
                newRow = Math.min(island.getRows() - 1, row + steps);
                break;
            case 3:
                newCol = Math.max(0, col - steps);
                break;
        }

        // Используем метод moveAnimal из класса Island
        island.moveAnimal(this, newRow, newCol);
    }

    protected void reproduce(Island island) {
        if (!isAlive()) return;

        Random random = new Random();
        if (random.nextDouble() <= getReproductionProbability()) {
            // Находим партнера для размножения
            Animal partner = findMate(island);
            if (partner != null && partner.isAlive()) {
                // Создаем потомство
                Animal offspring = createOffspring();

                // Добавляем потомство на остров
                island.addLivingBeing(offspring, row, col);
                System.out.println(getName() + " reproduced and created " + offspring.getName());
            }
        }
    }

    protected void growOlder(Island island) {
        if (!isAlive()) return;

        maxAge--;
        if (maxAge <= 0) {
            die(island);
        }
    }

    public void die(Island island) {
        if (isAlive()) {
            setAlive(false);
            island.removeLivingBeing(this);
            System.out.println(getName() + " died.");
        }
    }

    // Abstract methods to be implemented by subclasses
    protected abstract Animal createOffspring();

    protected abstract Animal findMate(Island island);

    public abstract void eat(Island island, Object food);

}