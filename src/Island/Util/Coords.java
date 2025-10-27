package Island.Util;

import lombok.Getter;

import java.util.concurrent.ThreadLocalRandom;

public class Coords {
    @Getter
    private int x, y;


    public Coords(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Coords getNewCoords(int islandLength, int islandWidth) {
        int movement;
        boolean success = false;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        Coords oldCoords = new Coords(this.getX(), this.getY());

        while (!success) {
            switch (movement = random.nextInt(0, 4)) {
                case 0 -> { // UP
                    while (true) {
                        if (y + movement < islandWidth) {
                            y += movement;
                            success = true;
                            break;
                        } else {
                            movement--;
                        }
                    }
                }
                case 1 -> { // DOWN
                    while (true) {
                        if (y - movement >= 0) {
                            y -= movement;
                            success = true;
                            break;
                        } else {
                            movement--;
                        }
                    }
                }
                case 2 -> { // LEFT
                    while (true) {
                        if (x - movement >= 0) {
                            x -= movement;
                            success = true;
                            break;
                        } else {
                            movement--;
                        }
                    }
                }
                case 3 -> { //RIGHT
                    while (true) {
                        if (x + movement < islandLength) {
                            x += movement;
                            success = true;
                            break;
                        } else {
                            movement--;
                        }
                    }
                }
            }
            if (oldCoords.getX() == x && oldCoords.getY() == y) {
                success = false;
            }
        }
        return new Coords(x, y);
    }
}
