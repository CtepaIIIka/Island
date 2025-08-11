package island;

import animal.Animal;
import island.Plants.Plant;
import animal.Predator.Wolf;
import animal.Predator.Fox;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Island {
    private int rows;
    private int cols;
    private Cell[][] island;
    private final ExecutorService executorService;


    public Island(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.island = new Cell[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                island[i][j] = new Cell();
            }
        }
        this.executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public void addLivingBeing(Object being, int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            island[row][col].addLivingBeing(being);
            if (being instanceof Animal) {
                Animal animal = (Animal) being;
                animal.setRow(row);
                animal.setCol(col);
            }
        } else {
            System.out.println("Недопустимые координаты: row=" + row + ", col=" + col);
        }
    }

    public void removeLivingBeing(Object being) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (island[i][j].getLivingBeings().contains(being)) {
                    island[i][j].removeLivingBeing(being);
                    if (being instanceof Animal) {
                        Animal animal = (Animal) being;
                        animal.die(this);
                    }
                    return;
                }
            }
        }
    }

    public List<Object> getNearbyObjects(int row, int col, int radius) {
        List<Object> nearbyObjects = new ArrayList<>();
        for (int i = Math.max(0, row - radius); i <= Math.min(rows - 1, row + radius); i++) {
            for (int j = Math.max(0, col - radius); j <= Math.min(cols - 1, col + radius); j++) {
                if (i != row || j != col) { // Исключаем саму клетку
                    nearbyObjects.addAll(island[i][j].getLivingBeings());
                }
            }
        }
        return nearbyObjects;
    }

    public void simulateStep() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                List<Object> livingBeings = new ArrayList<>(island[i][j].getLivingBeings());

                for (Object being : livingBeings) {
                    if (being instanceof Animal) {
                        Animal animal = (Animal) being;
                        //executorService.submit(() -> animal.act(this));
                        animal.act(this);
                    } else if (being instanceof Plant) {
                        // Растения пока ничего не делают
                    }
                }
            }
        }

        //Завершаем работу executorService и дожидаемся завершения всех задач
        executorService.shutdown();
        try {
            executorService.awaitTermination(800, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void printStatistics() {
        int numPlants = 0;
        int numWolves = 0;
        int numFoxes = 0;
        int numBoars = 0;
        int numDeer = 0;
        int numGoats = 0;
        int numHorses = 0;
        int numMice = 0;
        int numRabbits = 0;
        int numSheep = 0;


        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                List<Object> livingBeings = island[i][j].getLivingBeings();

                for (Object being : livingBeings) {
                    if (being instanceof Plant) {
                        numPlants++;
                    } else if (being instanceof Wolf) {
                        numWolves++;
                    } else if (being instanceof Fox) {
                        numFoxes++;
                    } else if (being instanceof animal.Herbivore.Boar) {
                        numBoars++;
                    } else if (being instanceof animal.Herbivore.Deer) {
                        numDeer++;
                    } else if (being instanceof animal.Herbivore.Goat) {
                        numGoats++;
                    } else if (being instanceof animal.Herbivore.Horse) {
                        numHorses++;
                    } else if (being instanceof animal.Herbivore.Mouse) {
                        numMice++;
                    } else if (being instanceof animal.Herbivore.Rabbit) {
                        numRabbits++;
                    } else if (being instanceof animal.Herbivore.Sheep) {
                        numSheep++;
                    }
                }
            }
        }
        System.out.println("Количество растений: " + numPlants);
        System.out.println("Количество волков: " + numWolves);
        System.out.println("Количество лис: " + numFoxes);
        System.out.println("Количество кабанов: " + numBoars);
        System.out.println("Количество оленей: " + numDeer);
        System.out.println("Количество коз: " + numGoats);
        System.out.println("Количество лошадей: " + numHorses);
        System.out.println("Количество мышей: " + numMice);
        System.out.println("Количество кроликов: " + numRabbits);
        System.out.println("Количество овец: " + numSheep);

    }
    public Cell getCell(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return island[row][col];
        } else {
            return null; // Или выбросить исключение, если координаты недопустимы
        }
    }
    public void moveAnimal(Animal animal, int newRow, int newCol) {
        int oldRow = animal.getRow();
        int oldCol = animal.getCol();

        // Проверяем, что новые координаты находятся в пределах острова
        if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
            // Удаляем животное из старой клетки
            island[oldRow][oldCol].removeLivingBeing(animal);

            // Добавляем животное в новую клетку
            island[newRow][newCol].addLivingBeing(animal);

            // Обновляем координаты животного
            animal.setRow(newRow);
            animal.setCol(newCol);
        } else {
            // Если новые координаты недопустимы, ничего не делаем
            System.out.println("Попытка перемещения за пределы острова!");
        }
    }
}