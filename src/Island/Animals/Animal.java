package Island.Animals;

import Island.Animals.Herbivores.*;
import Island.Animals.Herbivores.Plants.Plant;
import Island.Animals.Predators.*;
import Island.Util.*;
import Island.Util.Interface.Eatable;
import Island.Util.Interface.Rebornable;
import Island.Util.Interface.Runnable;
import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Animal implements Runnable, Eatable, Rebornable {
    /*
            • Вероятность 1-го животного съесть 2-е животное/растение.
            • ID существа соответствует индексу массива. 0 - 15.
            • Растение не может есть, только может быть съеденным.
            • Размер CHANCE_EAT_ANIMAL[ ↑14↓ ][ ←15→ ].

                Wolf ID = 0
                Boa ID = 1
                Fox ID = 2
                Bear ID = 3
                Eagle ID = 4
                Horse ID = 5
                Deer ID = 6
                Rabbit ID = 7
                Mouse ID = 8
                Goat ID = 9
                Sheep ID = 10
                Boar ID = 11
                Buffalo ID = 12
                Duck ID = 13
                Caterpillar ID = 14
                Plant ID = 15
    */
    private static final int[][] CHANCE_EAT_ANIMAL = {
            {0, 0, 0, 0, 0, 10, 15, 60, 80, 60, 70, 15, 10, 40, 0, 0},
            {0, 0, 15, 0, 0, 0, 0, 20, 40, 0, 0, 0, 0, 10, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 70, 90, 0, 0, 0, 0, 60, 40, 0},
            {0, 80, 0, 0, 0, 40, 80, 80, 90, 70, 70, 50, 20, 10, 0, 0},
            {0, 0, 10, 0, 0, 0, 0, 90, 90, 0, 0, 0, 0, 80, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 90, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 50, 0, 0, 0, 0, 0, 90, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 90, 100},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 100}
    };

    @Setter
    @Getter
    protected int x, y;
    @Setter
    @Getter
    protected boolean aLive = true;
    @Setter
    @Getter
    protected int currentHealth = 5;
    @Getter
    protected AnimalType type;
    @Getter
    protected int ID;
    @Getter
    protected double WEIGHT;
    @Getter
    protected double MAX_SATURATION;
    @Getter
    protected double POPULATION_MULTIPLIER;
    @Getter
    protected int MAX_VALUE_IN_LOCATION;
    @Getter
    protected int SPEED;
    @Setter
    @Getter
    private boolean flagRun = false;
    @Setter
    @Getter
    private boolean flagReborn = false;
    @Getter
    @Setter
    private double currentSaturation;

    public boolean eat(Animal animal) {
        if (currentSaturation <= MAX_SATURATION * 0.7) {
            if (this.getType() != animal.getType()) {
                int chance = getChance(animal);
                if (chance == 0) {
                    return false;
                } else if (chance == 100) {
                    currentSaturation = Math.max(MAX_SATURATION, currentSaturation + animal.getWEIGHT());
                    this.setALive(false);
                    return true;
                } else if (ThreadLocalRandom.current().nextInt(1, 101) <= chance) {
                    currentSaturation = Math.max(MAX_SATURATION, currentSaturation + animal.getWEIGHT());
                    this.setALive(false);
                    return true;
                }
            }
        }
        return false;
    }

    public Coords run(int length, int width) {
        flagRun = true;
        return new Coords(x, y).getNewCoords(length, width);
    }

    public void reborn(Animal female, Animal kid) {
        this.flagReborn = true;
        female.setFlagReborn(true);
        kid.setFlagReborn(true);
    }

    protected Animal(int x, int y) {
        this.x = x;
        this.y = y;
        setParameters(this.getClass());
    }

    private void setParameters(Class<? extends Animal> clazz) {

        if (clazz == Wolf.class) {
            type = AnimalType.WOLF;
            this.ID = 0;
            this.WEIGHT = 50.0;
            this.MAX_SATURATION = 8.0;
            this.POPULATION_MULTIPLIER = 0.1;
            this.MAX_VALUE_IN_LOCATION = 30;
            this.SPEED = 3;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Boa.class) {
            type = AnimalType.BOA;
            this.ID = 1;
            this.WEIGHT = 15.0;
            this.MAX_SATURATION = 3.0;
            this.POPULATION_MULTIPLIER = 0.15;
            this.MAX_VALUE_IN_LOCATION = 30;
            this.SPEED = 1;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Fox.class) {
            type = AnimalType.FOX;
            this.ID = 2;
            this.WEIGHT = 8.0;
            this.MAX_SATURATION = 2.0;
            this.POPULATION_MULTIPLIER = 0.13;
            this.MAX_VALUE_IN_LOCATION = 30;
            this.SPEED = 2;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Bear.class) {
            type = AnimalType.BEAR;
            this.ID = 3;
            this.WEIGHT = 500.0;
            this.MAX_SATURATION = 80.0;
            this.POPULATION_MULTIPLIER = 0.09;
            this.MAX_VALUE_IN_LOCATION = 5;
            this.SPEED = 2;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Eagle.class) {
            type = AnimalType.EAGLE;
            this.ID = 4;
            this.WEIGHT = 6.0;
            this.MAX_SATURATION = 1.0;
            this.POPULATION_MULTIPLIER = 0.2;
            this.MAX_VALUE_IN_LOCATION = 20;
            this.SPEED = 3;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Horse.class) {
            type = AnimalType.HORSE;
            this.ID = 5;
            this.WEIGHT = 400.0;
            this.MAX_SATURATION = 60.0;
            this.POPULATION_MULTIPLIER = 0.19;
            this.MAX_VALUE_IN_LOCATION = 20;
            this.SPEED = 4;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Deer.class) {
            type = AnimalType.DEER;
            this.ID = 6;
            this.WEIGHT = 300.0;
            this.MAX_SATURATION = 50.0;
            this.POPULATION_MULTIPLIER = 0.3;
            this.MAX_VALUE_IN_LOCATION = 20;
            this.SPEED = 4;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Rabbit.class) {
            type = AnimalType.RABBIT;
            this.ID = 7;
            this.WEIGHT = 2.0;
            this.MAX_SATURATION = 0.45;
            this.POPULATION_MULTIPLIER = 1.1;
            this.MAX_VALUE_IN_LOCATION = 150;
            this.SPEED = 2;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Mouse.class) {
            type = AnimalType.MOUSE;
            this.ID = 8;
            this.WEIGHT = 0.05;
            this.MAX_SATURATION = 0.01;
            this.POPULATION_MULTIPLIER = 0.9;
            this.MAX_VALUE_IN_LOCATION = 500;
            this.SPEED = 1;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Goat.class) {
            type = AnimalType.GOAT;
            this.ID = 9;
            this.WEIGHT = 60.0;
            this.MAX_SATURATION = 10.0;
            this.POPULATION_MULTIPLIER = 0.15;
            this.MAX_VALUE_IN_LOCATION = 140;
            this.SPEED = 3;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Sheep.class) {
            type = AnimalType.SHEEP;
            this.ID = 10;
            this.WEIGHT = 70.0;
            this.MAX_SATURATION = 15.0;
            this.POPULATION_MULTIPLIER = 0.1;
            this.MAX_VALUE_IN_LOCATION = 140;
            this.SPEED = 3;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Boar.class) {
            type = AnimalType.BOAR;
            this.ID = 11;
            this.WEIGHT = 400.0;
            this.MAX_SATURATION = 50.0;
            this.POPULATION_MULTIPLIER = 0.12;
            this.MAX_VALUE_IN_LOCATION = 50;
            this.SPEED = 2;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Buffalo.class) {
            type = AnimalType.BUFFALO;
            this.ID = 12;
            this.WEIGHT = 700.0;
            this.MAX_SATURATION = 100.0;
            this.POPULATION_MULTIPLIER = 0.1;
            this.MAX_VALUE_IN_LOCATION = 10;
            this.SPEED = 3;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Duck.class) {
            type = AnimalType.DUCK;
            this.ID = 13;
            this.WEIGHT = 1.0;
            this.MAX_SATURATION = 0.15;
            this.POPULATION_MULTIPLIER = 0.4;
            this.MAX_VALUE_IN_LOCATION = 200;
            this.SPEED = 4;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Caterpillar.class) {
            type = AnimalType.CATERPILLAR;
            this.ID = 14;
            this.WEIGHT = 0.01;
            this.MAX_SATURATION = 0;
            this.POPULATION_MULTIPLIER = 1.5;
            this.MAX_VALUE_IN_LOCATION = 1000;
            this.SPEED = 0;
            this.currentSaturation = MAX_SATURATION;

        }
        else if (clazz == Plant.class) {
            type = AnimalType.PLANT;
            this.ID = 15;
            this.WEIGHT = 1.0;
            this.MAX_SATURATION = 0;
            this.POPULATION_MULTIPLIER = 20 ;
            this.MAX_VALUE_IN_LOCATION = 200;
            this.SPEED = 0;
            this.currentSaturation = MAX_SATURATION;

        }
    }

    private int getChance(Animal eatAnimal) {
        if (this.getType() == AnimalType.PLANT) {
            return 0;
        }
        return CHANCE_EAT_ANIMAL[this.ID][eatAnimal.ID];
    }
}
