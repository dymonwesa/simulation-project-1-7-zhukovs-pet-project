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
        worldMap.moveHerbivores();
        worldMap.movePredators();
    }

    public void printSomeMove(int c) {

        for (int i = 0; i < c; i++) {
            if (worldMap.getCountOfHerbivore() <= 0) {
                System.out.println("ТРАВОЯДНЫЕ ВЫМЕРЛИ");
            } else {
                for (int j = 0; j < 50; j++) {
                    System.out.println();
                }
                worldMap.moveHerbivores();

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
