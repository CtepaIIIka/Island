package animal.Herbivore;

import animal.Animal;
import island.Island;
import island.Plants.Plant;

import java.util.Random;

public class Sheep extends Animal {

    private static final double WEIGHT = 40;
    private static final int MAX_ANIMALS_PER_CELL = 140;
    private static final int MAX_SPEED = 2;
    private static final double FOOD_PER_DAY = 5;

    public Sheep(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Sheep() {
        //Устанавливаем значения по умолчанию для овцы
        super("🐑", 70, 80, 2, 15, 0.2);
    }

    @Override
    public void act(Island island) {
        if (!isAlive()) return;

        // 1. Поиск еды
        Object food = findFood(island);

        // 2. Поедание еды
        if (food != null) {
            eat(island, food);
        } else {
            // 3. Перемещение, если не нашел еду
            move(island);
            //Уменьшаем энергию, даже если не поела
            setEnergy(getEnergy() - 5);
            if (getEnergy() <= 0) {
                die(island);
            }
        }

        //4. Размножение
        reproduce(island);

        //5. Старение
        growOlder(island);
    }

    private Object findFood(Island island) {
        if (!isAlive()) return null;

        //Ищем еду в радиусе 2 клеток
        for (Object nearbyObject : island.getNearbyObjects(getRow(), getCol(), 2)) {
            if (nearbyObject instanceof Plant) {
                return nearbyObject;
            }
        }
        return null;
    }

    @Override
    public void eat(Island island, Object food) {
        if (food instanceof Plant) {
            Plant plant = (Plant) food;
            setHealth(getHealth() + (int) (plant.getHealth() * 0.2)); //Восстанавливаем здоровье
            setEnergy(getEnergy() + (int) (plant.getSize() * 0.3)); //Восстанавливаем энергию
            island.removeLivingBeing(plant); //Удаляем съеденное растение с острова
            System.out.println(getName() + " ate " + plant.getName());
        } else {
            move(island); //Если не удалось поесть, перемещаемся
            setEnergy(getEnergy() - 5);
        }
    }

    @Override
    protected Animal createOffspring() {
        //Создаем новую овцу со случайными характеристиками (можно сделать более сложную логику)
        Random random = new Random();
        int health = random.nextInt(80);
        int energy = random.nextInt(90);
        return new Sheep("Lamb", health, energy, 2, 14, 0.2);
    }

    @Override
    protected Animal findMate(Island island) {
        return null;
    }


}