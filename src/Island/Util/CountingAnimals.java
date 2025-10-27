package Island.Util;

import Island.Animals.Animal;
import lombok.Getter;

public class CountingAnimals {
    public CountingAnimals(boolean isGlobalCounting) {
        this.isGlobalCounting = isGlobalCounting;
    }

    public CountingAnimals() {
    }

    @Getter
    private boolean isGlobalCounting = false;
    @Getter
    private int wolf = 0;
    @Getter
    private int boa = 0;
    @Getter
    private int fox = 0;
    @Getter
    private int bear = 0;
    @Getter
    private int eagle = 0;
    @Getter
    private int horse = 0;
    @Getter
    private int deer = 0;
    @Getter
    private int rabbit = 0;
    @Getter
    private int mouse = 0;
    @Getter
    private int goat = 0;
    @Getter
    private int sheep = 0;
    @Getter
    private int boar = 0;
    @Getter
    private int buffalo = 0;
    @Getter
    private int duck = 0;
    @Getter
    private int caterpillar = 0;
    @Getter
    private int plant = 0;
    @Getter
    private int allAnimals = 0;

    public boolean add(Animal animal) {
        switch (animal.getType()) {
            case WOLF -> {
                if (wolf+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    wolf++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case BOA -> {
                if (boa+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    boa++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case FOX -> {
                if (fox+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    fox++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case BEAR -> {
                if (bear+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    bear++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case EAGLE -> {
                if (eagle+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    eagle++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case HORSE -> {
                if (horse+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    horse++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case DEER -> {
                if (deer+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    deer++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case RABBIT -> {
                if (rabbit+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    rabbit++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case MOUSE -> {
                if (mouse+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    mouse++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case GOAT -> {
                if (goat+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    goat++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case SHEEP -> {
                if (sheep+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    sheep++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case BOAR -> {
                if (boar+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    boar++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case BUFFALO -> {
                if (buffalo+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    buffalo++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case DUCK -> {
                if (duck+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    duck++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case CATERPILLAR -> {
                if (caterpillar+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    caterpillar++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            case PLANT -> {
                if (plant+1 <= animal.getMAX_VALUE_IN_LOCATION() || isGlobalCounting) {
                    plant++;
                    allAnimals++;
                    return true;
                } else return false;
            }
            default -> {
                return false;
            }
        }
    }

    public boolean remove(Animal animal) {
        switch (animal.getType()) {
            case WOLF -> {
                if (wolf > 0) {
                    wolf--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case BOA -> {
                if (boa > 0) {
                    boa--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case FOX -> {
                if (fox > 0) {
                    fox--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case BEAR -> {
                if (bear > 0) {
                    bear--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case EAGLE -> {
                if (eagle > 0) {
                    eagle--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case HORSE -> {
                if (horse > 0) {
                    horse--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case DEER -> {
                if (deer > 0) {
                    deer--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case RABBIT -> {
                if (rabbit > 0) {
                    rabbit--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case MOUSE -> {
                if (mouse > 0) {
                    mouse--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case GOAT -> {
                if (goat > 0) {
                    goat--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case SHEEP -> {
                if (sheep > 0) {
                    sheep--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case BOAR -> {
                if (boar > 0) {
                    boar--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case BUFFALO -> {
                if (buffalo > 0) {
                    buffalo--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case DUCK -> {
                if (duck > 0) {
                    duck--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case CATERPILLAR -> {
                if (caterpillar > 0) {
                    caterpillar--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            case PLANT -> {
                if (plant > 0) {
                    plant--;
                    allAnimals--;
                    return true;
                } else return false;
            }
            default -> {
                return false;
            }
        }
    }

}
