package animal.Herbivore;

import animal.Animal;
import island.Island;
import island.Plants.Plant;

import java.util.Random;

public class Boar extends Animal {

    private static final double WEIGHT = 400;
    private static final int MAX_ANIMALS_PER_CELL = 50;
    private static final int MAX_SPEED = 2;
    private static final int FOOD_PER_DAY = 50;

    public Boar(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Boar() {
        //Устанавливаем значения по умолчанию для борова
        super("\uD83D\uDC17", 150, 80, 2, 30, 0.08);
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
            setEnergy(getEnergy() - 10);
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
        //Создаем нового борова со случайными характеристиками (можно сделать более сложную логику)
        Random random = new Random();
        int health = random.nextInt(120);
        int energy = random.nextInt(100);
        int speed = random.nextInt(2) + 1; //Скорость от 1 до 2
        return new Boar("BoarPup", health, energy, speed, 25, 0.08);
    }

    @Override
    protected Animal findMate(Island island) {
        return null;
    }


}