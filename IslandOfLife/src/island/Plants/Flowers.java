package island.Plants;

import island.Island;
import island.Plants.Plant;

public class Flowers extends Plant {

    public Flowers() {
        super("Flowers", 30, 3);
    }

    @Override
    public void act(Island island) {
        setSize(getSize() + 1);
        setHealth(getHealth() + 3); // Цветы быстрее восстанавливают здоровье
    }
}