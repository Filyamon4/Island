package Island.Util;

import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import Island.*;
import Island.Animals.Animal;

import static Island.Island.animalFactory;
import static Island.Island.gCA;

public class ManagerThreadPool {
    private final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(32);
    Location[][] locations;

    public ManagerThreadPool(Location[][] locations) throws InterruptedException {
        this.locations = locations;
        start();
    }

    private synchronized void start() throws InterruptedException {
        downHealthAndSaturation();
        printStatistic();
        plantGrowth();
        checkOfDead();
        while (true) {
            wait(2);
            allEat();
            allReborn();
            allRun();
        }
    }

    private void printStatistic() {
        Runnable runnable = () -> System.out.printf("""
                        
                        • Всего живых существ на текущий момент: %s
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
                        
                        """,
                gCA.getAllAnimals(),
                gCA.getWolf(),
                gCA.getBoa(),
                gCA.getFox(),
                gCA.getBear(),
                gCA.getEagle(),
                gCA.getHorse(),
                gCA.getDeer(),
                gCA.getRabbit(),
                gCA.getMouse(),
                gCA.getGoat(),
                gCA.getSheep(),
                gCA.getBoar(),
                gCA.getBuffalo(),
                gCA.getDuck(),
                gCA.getCaterpillar(),
                gCA.getPlant());
        scheduledThreadPoolExecutor.scheduleAtFixedRate(runnable, 1, 2, TimeUnit.SECONDS);
    }

    private synchronized void checkOfDead() {
        Runnable runnable = () -> {
            if (gCA.getAllAnimals() != 0 && gCA.getAllAnimals() != gCA.getPlant()) {
                for (int x = 0; x < locations.length; x++) {
                    for (int y = 0; y < locations[x].length; y++) {
                        List<Animal> list = locations[x][y].getListAnimals();
                        for (int i = 0; i < list.size(); i++) {
                            Animal animal = list.get(i);
                            if (!animal.isALive()) {
                                locations[x][y].remove(animal);
                            }
                        }
                    }
                }
            } else {
                System.out.print("В мире не осталось животных.");
                if(gCA.getPlant() == gCA.getAllAnimals()) {
                    System.out.println("\nОстались только растения");
                } else System.out.println();
                System.out.println("Симуляция остановлена.");
                scheduledThreadPoolExecutor.shutdown();
            }
        };
        scheduledThreadPoolExecutor.scheduleAtFixedRate(runnable, 1, 1, TimeUnit.SECONDS);
    }

    private void downHealthAndSaturation() {
        Runnable runnable = () -> {
            for (Location[] locations : this.locations) {
                for (Location locationArr : locations) {
                    for (Animal animal : locationArr.getListAnimals()) {
                        animal.setCurrentHealth(animal.getCurrentHealth() - 1);
                        animal.setCurrentSaturation(animal.getCurrentHealth() - animal.getMAX_SATURATION() * 0.05);
                        if (animal.getCurrentHealth() <= 0 || animal.getCurrentSaturation() <= -10) {
                            animal.setALive(false);
                        }
                    }
                }
            }
        };
        scheduledThreadPoolExecutor.scheduleAtFixedRate(runnable, 1, 1, TimeUnit.SECONDS);
    }

    private synchronized void allRun() {
        if ((locations.length > 1 || locations[0].length > 1)) {
            for (int x = 0; x < locations.length; x++) {
                for (int y = 0; y < locations[0].length; y++) {
                    List<Animal> list = locations[x][y].getListAnimals();
                    for (int i = 0; i < list.size(); i++) {
                        Animal animal = list.get(i);
                        if (!animal.isFlagRun()) {
                            Coords newCoords = animal.run(locations.length, locations[0].length);
                            if (this.locations[newCoords.getX()][newCoords.getY()].add(animal)) {
                                this.locations[animal.getX()][animal.getY()].remove(animal);
                                animal.setX(newCoords.getX());
                                animal.setY(newCoords.getY());
                            }
                        }
                    }
                }
            }

            for (Location[] locationArr : locations) {
                for (Location location : locationArr) {
                    for (Animal animal : location.getListAnimals()) {
                        animal.setFlagRun(false);
                    }
                }
            }
        }
//
//        if ((locations.length > 1 || locations[0].length > 1)) {
//            for (Location[] locationArr : locations) {
//                for (Location location : locationArr) {
//                    for (Animal animal : location.getListAnimals()) {
//                        if (!animal.isFlagRun()) {
//                            Coords newCoords = animal.run(locations.length, locations[0].length);
//                            if (this.locations[newCoords.getX()][newCoords.getY()].add(animal)) {
//                                this.locations[animal.getX()][animal.getY()].remove(animal);
//                                animal.setX(newCoords.getX());
//                                animal.setY(newCoords.getY());
//                            }
//                        }
//                    }
//                }
//            }
//
//            for (Location[] locationArr : locations) {
//                for (Location location : locationArr) {
//                    for (Animal animal : location.getListAnimals()) {
//                        animal.setFlagRun(false);
//                    }
//                }
//            }
//        }
    }

    private synchronized void allEat() {
        for (int x = 0; x < locations.length; x++) {
            for (int y = 0; y < locations[x].length; y++) {
                List<Animal> list = locations[x][y].getListAnimals();
                for (int i = 0; i < list.size(); i++) {
                    Animal animal = list.get(i);
                    for (int j = 0; j < list.size(); j++) {
                        Animal eatAnimal = list.get(j);
                        if (animal != eatAnimal) {
                            if (animal.eat(eatAnimal) && animal.getMAX_SATURATION() != 0) {
                                locations[x][y].remove(eatAnimal);
                            }
                        }
                    }
                }
            }
        }
    }

    private synchronized void allReborn() {
        for (int x = 0; x < locations.length; x++) {
            for (int y = 0; y < locations[x].length; y++) {
                List<Animal> list = locations[x][y].getListAnimals();
                for (int i = 0; i < list.size(); i++) {
                    Animal male = list.get(i);
                    for (int n = 0; n < list.size(); n++) {
                        Animal female = list.get(n);
                        if (male.getType() != AnimalType.PLANT && female.getType() != AnimalType.PLANT) {
                            if (male != female) {
                                if (male.getType() == female.getType()) {
                                    if (!male.isFlagReborn() && !female.isFlagReborn()) {
                                        Animal kid = animalFactory(male.getX(), male.getY(), male.getType());
                                        if (kid != null && locations[x][y].add(kid)) {
                                            male.reborn(female, kid);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        try {
            wait(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (Location[] locationArr : locations) {
            for (Location location : locationArr) {
                for (Animal animal : location.getListAnimals()) {
                    animal.setFlagReborn(false);
                }
            }
        }
    }

    private synchronized void plantGrowth() {
        Runnable runnable = () -> {
            if (gCA.getPlant() != gCA.getAllAnimals() || gCA.getAllAnimals() == 0) {
                int x = ThreadLocalRandom.current().nextInt(locations.length);
                int y = ThreadLocalRandom.current().nextInt(locations[0].length);
                locations[x][y].add(animalFactory(x, y, AnimalType.PLANT));
            }
        };
        int spawnTime = Math.max(400, Math.min((int) (1000 / (locations.length * locations[0].length * 0.5)), 1000));
        scheduledThreadPoolExecutor.scheduleAtFixedRate(runnable, 1000, spawnTime, TimeUnit.MILLISECONDS);
    }
}
