package Simulation;

import Entity.Creature.Animals.Herbivore;
import WorldMap.WorldMap;

import javax.crypto.spec.PSource;

public class Simulation {
    WorldMap worldMap;

    public Simulation(int widthOfMap, int heightOfMap) {
        this.worldMap = new WorldMap(widthOfMap, heightOfMap);
    }

    public Simulation() {
        this.worldMap = new WorldMap();
    }

    public void printResult() {
        worldMap.printWorldMap();
    }

    public void makeMove() {
        if (worldMap.getCountOfHerbivore() <= 0) {
            System.out.println("ТРАВОЯДНЫЕ ВЫМЕРЛИ");
        } else {
            worldMap.moveHerbivores();
            for (int i = 0; i < 3; i++) {
                worldMap.movePredators();
            }
        }
    }

    public void printSomeMove(int c) {
        while (Herbivore.isAlive()) {
            for (int i = 0; i < c; i++) {
                for (int j = 0; j < 50; j++) {
                    System.out.println();
                }
                makeMove();
                worldMap.printWorldMap();
                try {
                    Thread.sleep(750);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}



