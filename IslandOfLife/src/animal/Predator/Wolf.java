package animal.Predator;

import animal.Animal;
import animal.Herbivore.Boar;
import animal.Herbivore.Deer;
import animal.Herbivore.Goat;
import animal.Herbivore.Horse;
import animal.Herbivore.Mouse;
import animal.Herbivore.Rabbit;
import animal.Herbivore.Sheep;
import island.Island;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Wolf extends Animal {

    private static final double WEIGHT = 50;
    private static final int MAX_ANIMALS_PER_CELL = 8;
    private static final int MAX_SPEED = 3;
    private static final int FOOD_PER_DAY = 8;

    public Wolf(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Wolf() {
        // Устанавливаем значения по умолчанию для волка
        super("🐺", 50, 30, 3, 12, 0.1);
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
        Random random = new Random();
        List<Object> nearbyObjects = island.getNearbyObjects(getRow(), getCol(), 2); // Ищем в радиусе 2 клеток
        List<Object> edibleAnimals = new ArrayList<>();
        for (Object object : nearbyObjects) {
            if (object instanceof Rabbit || object instanceof Mouse || object instanceof Boar || object instanceof Deer || object instanceof Goat || object instanceof Sheep) { // Волк ест всех этих животных
                edibleAnimals.add(object);
            }
        }
        if (edibleAnimals.isEmpty()) return null;
        return edibleAnimals.get(random.nextInt(edibleAnimals.size()));
    }

    @Override
    public void eat(Island island, Object food) {
        if (food instanceof Rabbit) {
            Rabbit rabbit = (Rabbit) food;
            if (rabbit.isAlive()) {
                setHealth(getHealth() + 30); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 20); // Восстанавливаем энергию
                island.removeLivingBeing(rabbit); // Удаляем съеденного кролика с острова
                System.out.println(getName() + " ate " + rabbit.getName());
            }
        } else if (food instanceof Mouse) {
            Mouse mouse = (Mouse) food;
            if (mouse.isAlive()) {
                setHealth(getHealth() + 15); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 10); // Восстанавливаем энергию
                island.removeLivingBeing(mouse); // Удаляем съеденную мышь с острова
                System.out.println(getName() + " ate " + mouse.getName());
            }
        }  else if (food instanceof Boar) {
            Boar boar = (Boar) food;
            if (boar.isAlive()) {
                setHealth(getHealth() + 40); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 30); // Восстанавливаем энергию
                island.removeLivingBeing(boar); // Удаляем съеденного кабана с острова
                System.out.println(getName() + " ate " + boar.getName());
            }
        } else if (food instanceof Deer) {
            Deer deer = (Deer) food;
            if (deer.isAlive()) {
                setHealth(getHealth() + 50); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 40); // Восстанавливаем энергию
                island.removeLivingBeing(deer); // Удаляем съеденного оленя с острова
                System.out.println(getName() + " ate " + deer.getName());
            }
        } else if (food instanceof Goat) {
            Goat goat = (Goat) food;
            if (goat.isAlive()) {
                setHealth(getHealth() + 35); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 25); // Восстанавливаем энергию
                island.removeLivingBeing(goat); // Удаляем съеденную козу с острова
                System.out.println(getName() + " ate " + goat.getName());
            }
        } else if (food instanceof Sheep) {
            Sheep sheep = (Sheep) food;
            if (sheep.isAlive()) {
                setHealth(getHealth() + 45); // Восстанавливаем здоровье
                setEnergy(getEnergy() + 35); // Восстанавливаем энергию
                island.removeLivingBeing(sheep); // Удаляем съеденную овцу с острова
                System.out.println(getName() + " ate " + sheep.getName());
            }
        }
    }

    @Override
    protected Animal createOffspring() {
        return new Wolf(); // Создаем нового волка
    }

    @Override
    protected Animal findMate(Island island) {
        List<Object> nearbyObjects = island.getNearbyObjects(getRow(), getCol(), 3); // Ищем партнера в радиусе 3 клеток

        for (Object object : nearbyObjects) {
            if (object instanceof Wolf && object != this) {
                Wolf potentialMate = (Wolf) object;
                if (potentialMate.isAlive())
                    return potentialMate;
            }
        }
        return null;
    }
}