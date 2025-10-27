package Island;

import Island.Animals.Animal;
import Island.Animals.Herbivores.*;
import Island.Animals.Herbivores.Plants.Plant;
import Island.Animals.Predators.*;
import Island.Util.AnimalType;
import Island.Util.CountingAnimals;
import Island.Util.ManagerThreadPool;
import lombok.Getter;

import java.util.concurrent.ThreadLocalRandom;

public class Island {
    @Getter
    private final int LENGTH;
    @Getter
    private final int WIDTH;
    @Getter
    private final Location[][] location;
    public static final CountingAnimals gCA = new CountingAnimals(true); //global Counting Animals


    public Island(int LENGTH, int WIDTH) {
        this.LENGTH = Math.max(LENGTH, 1);
        this.WIDTH = Math.max(WIDTH, 1);
        this.location = new Location[LENGTH][WIDTH];
    }

    public void start() throws InterruptedException {
        initializingLocation();
        initializingAnimals();
        new ManagerThreadPool(location);
    }

    private void initializingLocation() {
        for (int x = 0; x < LENGTH; x++) {
            for (int y = 0; y < WIDTH; y++) {
                location[x][y] = new Location(x, y);
            }
        }
    }

    private void initializingAnimals() {
        for (AnimalType type : AnimalType.values()) {
            Animal animal = animalFactory(0, 0, type);
            if (animal != null) {
                int count = Math.max((int) (animal.getPOPULATION_MULTIPLIER() * LENGTH * WIDTH), 3);
                for (int i = 0; i < count; i++) {
                    int x = ThreadLocalRandom.current().nextInt(0, LENGTH);
                    int y = ThreadLocalRandom.current().nextInt(0, WIDTH);
                    location[x][y].add(animalFactory(x, y, type));

                }
            }
        }
        System.out.printf("""
                Локация загружена.
                Создано игровое поле размером: %dx%d.
                Всего создано игровых локаций: %d.
                Всего создано существ: %d.
                Созданы существа:
                • WOLF - %d штук.
                • BOA - %d штук.
                • FOX - %d штук.
                • BEAR - %d штук.
                • EAGLE - %d штук.
                • HORSE - %d штук.
                • DEER - %d штук.
                • RABBIT - %d штук.
                • MOUSE - %d штук.
                • GOAT - %d штук.
                • SHEEP - %d штук.
                • BOAR - %d штук.
                • BUFFALO - %d штук.
                • DUCK - %d штук.
                • CATERPILLAR - %d штук.
                • PLANT - %d штук.
                
                """, LENGTH, WIDTH, LENGTH * WIDTH, gCA.getAllAnimals(), gCA.getWolf(), gCA.getBoa(), gCA.getFox(), gCA.getBear(), gCA.getEagle(), gCA.getHorse(), gCA.getDeer(), gCA.getRabbit(), gCA.getMouse(), gCA.getGoat(), gCA.getSheep(), gCA.getBoar(), gCA.getBuffalo(), gCA.getDuck(), gCA.getCaterpillar(), gCA.getPlant());
    }

    public static Animal animalFactory(int x, int y, AnimalType type) {
        switch (type) {
            case WOLF -> {
                return new Wolf(x, y);
            }
            case BOA -> {
                return new Boa(x, y);
            }
            case FOX -> {
                return new Fox(x, y);
            }
            case BEAR -> {
                return new Bear(x, y);
            }
            case EAGLE -> {
                return new Eagle(x, y);
            }
            case HORSE -> {
                return new Horse(x, y);
            }
            case DEER -> {
                return new Deer(x, y);
            }
            case RABBIT -> {
                return new Rabbit(x, y);
            }
            case MOUSE -> {
                return new Mouse(x, y);
            }
            case GOAT -> {
                return new Goat(x, y);
            }
            case SHEEP -> {
                return new Sheep(x, y);
            }
            case BOAR -> {
                return new Boar(x, y);
            }
            case BUFFALO -> {
                return new Buffalo(x, y);
            }
            case DUCK -> {
                return new Duck(x, y);
            }
            case CATERPILLAR -> {
                return new Caterpillar(x, y);
            }
            case PLANT -> {
                return new Plant(x, y);
            }
            default -> {
                return null;
            }
        }
    }
}