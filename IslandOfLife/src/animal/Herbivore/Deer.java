package animal.Herbivore;

import animal.Animal;
import island.Island;
import island.Plants.Plant;

import java.util.Random;

public class Deer extends Animal {

    private static final double WEIGHT = 300;
    private static final int MAX_ANIMALS_PER_CELL = 20;
    private static final int MAX_SPEED = 4;
    private static final int FOOD_PER_DAY = 50;

    public Deer(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Deer() {
        //Устанавливаем значения по умолчанию для оленя
        super("\uD83E\uDD8C", 120, 90, 3, 28, 0.1);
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
            //Уменьшаем энергию, даже если не поел
            setEnergy(getEnergy() - 8);
            if (getEnergy() <= 0) {
                die(island);
            }
        }

        //4. Размножение
        reproduce(island);

        //5. Старение
        growOlder(island);
    }

    private  Object findFood(Island island) {
        if (!isAlive()) return null;

        //Ищем еду в радиусе 3 клеток
        for (Object nearbyObject : island.getNearbyObjects(getRow(), getCol(), 3)) {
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
        //Создаем нового оленя со случайными характеристиками
        Random random = new Random();
        int health = random.nextInt(100);
        int energy = random.nextInt(110);
        int speed = random.nextInt(3) + 1; //Скорость от 1 до 4
        return new Deer("DeerPup", health, energy, speed, 26, 0.1);
    }

    @Override
    protected Animal findMate(Island island) {
        return null;
    }


}