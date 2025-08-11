import animal.Animal;
import animal.Herbivore.*;
import animal.Predator.*;
import island.Island;
import island.Plants.Plant;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // 1. Создание острова
        int rows = 80;
        int cols = 80;
        Island island = new Island(rows, cols);

        // 2. Заполнение острова животными и растениями
        populateIsland(island, rows, cols);

        // 3. Запуск симуляции
        simulate(island, 100);
    }

    private static void populateIsland(Island island, int rows, int cols) {
        Random random = new Random();

        // Заполнение растений
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int numPlants = random.nextInt(5); // До 5 растений в каждой клетке
                for (int k = 0; k < numPlants; k++) {
                    island.addLivingBeing(new Plant("🌿", 10, random.nextInt(5) + 5) {
                        @Override
                        public void act(Island island) {

                        }
                    }, i, j);
                }

                // Заполнение животных (примеры)
                if (random.nextDouble() < 0.1) {
                    Wolf wolf = new Wolf();
                    island.addLivingBeing(wolf, i, j);
                }
                if (random.nextDouble() < 0.2) {
                    Fox fox = new Fox();
                    island.addLivingBeing(fox, i, j);
                }
                if (random.nextDouble() < 0.3) {
                    Rabbit rabbit = new Rabbit();
                    island.addLivingBeing(rabbit, i, j);
                }
                if (random.nextDouble() < 0.15) {
                    Boar boar = new Boar();
                    island.addLivingBeing(boar, i, j);
                }
                // УДАЛЕНО:
                //if (random.nextDouble() < 0.05) {
                //    Bear bear = new Bear();
                //    island.addLivingBeing(bear, i, j);
                //}
                if (random.nextDouble() < 0.25) {
                    Mouse mouse = new Mouse();
                    island.addLivingBeing(mouse, i, j);
                }
                // Добавьте других животных по аналогии
            }
        }
    }

    private static void simulate(Island island, int numSteps) {
        for (int step = 1; step <= numSteps; step++) {
            System.out.println("------------------- Step " + step + " -------------------");

            // Действия всех живых существ на острове
            island.simulateStep();

            // Вывод статистики
            island.printStatistics();

            // Небольшая пауза для наглядности (опционально)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}