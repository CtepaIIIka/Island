package island.Plants;

import island.Island;



public class Bush extends Plant {

    public Bush() {
        super("Bush", 50, 10);
    }

    @Override
    public void act(Island island) {
        setSize(getSize() + 2);
        setHealth(getHealth() + 2);
    }
}