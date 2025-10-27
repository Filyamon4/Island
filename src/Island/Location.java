package Island;

import Island.Animals.Animal;
import Island.Util.CountingAnimals;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Location {
    @Getter
    private final int x;
    @Getter
    private final int y;
    @Getter
    private final List<Animal> listAnimals = new ArrayList<>();
    @Getter
    private final CountingAnimals countingAnimals = new CountingAnimals();

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public synchronized boolean add(Animal animal) {
        if (countingAnimals.add(animal)) {
            Island.gCA.add(animal);
            listAnimals.add(animal);
            return true;
        } else return false;
    }

    public synchronized void remove(Animal animal) {
        if (countingAnimals.remove(animal)) {
            Island.gCA.remove(animal);
            listAnimals.remove(animal);
        }
    }

}
