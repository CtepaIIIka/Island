package animal.Predator;

import animal.Animal;
import animal.Herbivore.Boar; // Убери это, если не используешь
import animal.Herbivore.Deer; // Убери это, если не используешь
import animal.Herbivore.Goat; // Убери это, если не используешь
import animal.Herbivore.Horse; // Убери это, если не используешь
import animal.Herbivore.Mouse; // Убери это, если не используешь
import animal.Herbivore.Rabbit; // Убери это, если не используешь
import animal.Herbivore.Sheep; // Убери это, если не используешь
import island.Island;

import java.util.List;
import java.util.Random;

public class Fox extends Animal {

    private static final double WEIGHT = 8;
    private static final int MAX_ANIMALS_PER_CELL = 30;
    private static final int MAX_SPEED = 2;
    private static final int FOOD_PER_DAY = 2;

    public Fox(String name, int health, int energy, int speed, int maxAge, double reproductionProbability) {
        super(name, health, energy, speed, maxAge, reproductionProbability);
    }

    public Fox() {
        //Устанавливаем значения по умолчанию для лисы
        super("\uD83E\uDD8A", 60, 50, 2, 20, 0.15);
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
            setEnergy(getEnergy() - 3);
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

        for (Object object : nearbyObjects) {
            if (object instanceof Rabbit || object instanceof Mouse) { // Лиса ест кроликов и мышей
                if (random.nextDouble() <= 0.7) // Шанс успешной охоты 70%
                    return object;
            }
        }
        return null;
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
        }
    }

    @Override
    protected Animal createOffspring() {
        return new Fox(); // Создаем новую лису
    }

    @Override
    protected Animal findMate(Island island) {
        List<Object> nearbyObjects = island.getNearbyObjects(getRow(), getCol(), 3); // Ищем партнера в радиусе 3 клеток

        for (Object object : nearbyObjects) {
            if (object instanceof Fox && object != this) {
                Fox potentialMate = (Fox) object;
                if (potentialMate.isAlive())
                    return potentialMate;
            }
        }
        return null;
    }
}