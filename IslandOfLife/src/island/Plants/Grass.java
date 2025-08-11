package island.Plants;

import island.Island;


public class Grass extends Plant {

    public Grass() {
        super("Grass", 20, 5); // Имя, здоровье, размер
    }

    @Override
    public void act(Island island) {
        // Просто увеличиваем размер
        setSize(getSize() + 1);
        setHealth(getHealth() + 1);
    }
}