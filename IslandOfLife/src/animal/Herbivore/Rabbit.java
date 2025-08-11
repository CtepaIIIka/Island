package animal.Herbivore;

import animal.Animal;
import island.Island;
import island.Plants.Plant;

import java.util.Random;

public class Rabbit extends Animal {

    private static final double WEIGHT = 1;
    private static final int MAX_ANIMALS_PER_CELL = 150;
    private static final int MAX_SPEED = 2;
    private static final double FOOD_PER_DAY = 1;

    public Rabbit(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Rabbit() {
        //Устанавливаем значения по умолчанию для кролика
        super("🐇", 50, 60, 2, 12, 0.4);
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
            setEnergy(getEnergy() - 4);
            if (getEnergy() <= 0) {
                die(island);
            }
        }

        //4. Размножение
        reproduce(island);

        //5. Старение
        growOlder(island);
    }

    private   Object findFood(Island island) {
        if (!isAlive()) return null;

        //Ищем еду в радиусе 2 клеток
        for (Object nearbyObject : island.getNearbyObjects(getRow(), getCol(), 2)) {
            if (nearbyObject instanceof Plant) {
                return nearbyObject;
            }
        }
        return null;
    }

    public void eat(Island island, Object food) {
        if (food instanceof Plant) {
            Plant plant = (Plant) food;
            setHealth(getHealth() + (int) (plant.getHealth() * 0.15)); //Восстанавливаем здоровье
            setEnergy(getEnergy() + (int) (plant.getSize() * 0.25)); //Восстанавливаем энергию
            island.removeLivingBeing(plant); //Удаляем съеденное растение с острова
            System.out.println(getName() + " ate " + plant.getName());
        } else {
            move(island); //Если не удалось поесть, перемещаемся
            setEnergy(getEnergy() - 4);
        }
    }

    @Override
    protected Animal createOffspring() {
        //Создаем нового кролика со случайными характеристиками (можно сделать более сложную логику)
        Random random = new Random();
        int health = random.nextInt(60);
        int energy = random.nextInt(70);
        return new Rabbit("RabbitKit", health, energy, 2, 10, 0.4);
    }

    @Override
    protected Animal findMate(Island island) {
        return null;
    }


}