package WorldMap;

import Entity.*;
import Entity.Creature.Animals.Herbivore;
import Entity.Creature.Animals.Predator;
import Entity.Environment.EmptyCell;
import Entity.Environment.Grass;
import Entity.Environment.Rock;
import Position.Position;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class WorldMap {

    private HashMap<Position, Entity> cells;
    private int widthOfMap;
    private int heightOfMap;
    private int sizeOfMap;
    Random random = new Random();


    public WorldMap(int widthOfMap, int heightOfMap) {
        this.cells = new HashMap<Position, Entity>();
        this.widthOfMap = widthOfMap;
        this.heightOfMap = heightOfMap;
        this.sizeOfMap = widthOfMap * heightOfMap;
        generateRandomObjectsOnMap();
    }

    public WorldMap() {
        this.cells = new HashMap<Position, Entity>();
        this.widthOfMap = 25;
        this.heightOfMap = 25;
        this.sizeOfMap = 25 * 25;
        generateRandomObjectsOnMap();
    }

    public int getWidthOfMap() {
        return widthOfMap;
    }

    public int getHeightOfMap() {
        return heightOfMap;
    }

    public int getSizeOfMap() {
        return sizeOfMap;
    }


    public void putEntityAt(Position position, Entity entity) {
        cells.put(position, entity);
    }

    public void removeEntity(Position position, Entity entity) {
        cells.remove(position, entity);
    }

    public String getCellOfMap(Position position) {
        return cells.get(position).toCell();
    }

    public Entity getEntityAt(Position position) {
        return cells.get(position);
    }

    public int getCountOfHerbivore(){
       return Herbivore.getNumberOfHerbivore();
    }




    //FILLING MAP
    public void fillEmptyMap() {
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                putEntityAt(new Position(columns, rows), new EmptyCell());
            }
        }
    }
    public void generateRandomObjectsOnMap() {
        fillEmptyMap();
        fillRandomPredatorOnMap(5);
        fillRandomHerbivoreOnMap(10);
        fillRandomGrassOnMap(20);
        fillRandomRockOnMap(30);
    }

    public void fillRandomHerbivoreOnMap(int number) {
        for (int i = 0; i < number; i++) {
            int columns = random.nextInt(1, getWidthOfMap() + 1);
            int rows = random.nextInt(1, getHeightOfMap() + 1);
            if (cells.get(new Position(columns, rows)) instanceof EmptyCell) {
                cells.put(new Position(columns, rows), new Herbivore());
            } else i--;
        }
    }

    public void fillRandomPredatorOnMap(int number) {
        for (int i = 0; i < number; i++) {
            int columns = random.nextInt(1, getWidthOfMap() + 1);
            int rows = random.nextInt(1, getHeightOfMap() + 1);
            if (cells.get(new Position(columns, rows)) instanceof EmptyCell) {
                cells.put(new Position(columns, rows), new Predator());
            } else i--;
        }
    }

    public void fillRandomGrassOnMap(int number) {
        for (int i = 0; i < number; i++) {
            int columns = random.nextInt(1, getWidthOfMap() + 1);
            int rows = random.nextInt(1, getHeightOfMap() + 1);
            if (cells.get(new Position(columns, rows)) instanceof EmptyCell) {
                cells.put(new Position(columns, rows), new Grass());
            } else i--;
        }
    }

    public void fillRandomRockOnMap(int number) {
        for (int i = 0; i < number; i++) {
            int columns = random.nextInt(1, getWidthOfMap() + 1);
            int rows = random.nextInt(1, getHeightOfMap() + 1);
            if (cells.get(new Position(columns, rows)) instanceof EmptyCell) {
                cells.put(new Position(columns, rows), new Rock());
            } else i--;
        }
    }
    //GET POSITION
    public Position getPosition(Entity entity){
        for (Map.Entry<Position,Entity> entry : cells.entrySet())
            if (entry.getValue().equals(entity)){
                return entry.getKey();
            }
        return null;
    }


    //GET POSITIONs
    public HashMap<Position, Herbivore> getHerbivorePosition() {
        HashMap<Position, Herbivore> herbivorePositionMap = new HashMap<>();
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                if (cells.get(new Position(columns, rows)) instanceof Herbivore) {
                    herbivorePositionMap.put(new Position(columns, rows), (Herbivore) cells.get(new Position(columns, rows)));
                }
            }
        }
        return herbivorePositionMap;
    }

    public HashMap<Position, Predator> getPredatorPosition() {
        HashMap<Position, Predator> PredatorPositionMap = new HashMap<>();
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                if (cells.get(new Position(columns, rows)) instanceof Predator) {
                    PredatorPositionMap.put(new Position(columns, rows), (Predator) cells.get(new Position(columns, rows)));
                }
            }
        }
        return PredatorPositionMap;
    }

    public HashMap<Position, Grass> getGrassPosition() {
        HashMap<Position, Grass> GrassPositionMap = new HashMap<>();
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                if (cells.get(new Position(columns, rows)) instanceof Grass) {
                    GrassPositionMap.put(new Position(columns, rows), (Grass) cells.get(new Position(columns, rows)));
                }
            }
        }
        return GrassPositionMap;
    }

    public HashMap<Position, Rock> getRockPosition() {
        HashMap<Position, Rock> RockPositionMap = new HashMap<>();
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                if (cells.get(new Position(columns, rows)) instanceof Rock) {
                    RockPositionMap.put(new Position(columns, rows), (Rock) cells.get(new Position(columns, rows)));
                }
            }
        }
        return RockPositionMap;
    }

    //MOVE ANIMALS
    public void moveHerbivores() {
        if (Herbivore.isAlive()) {
            for (Map.Entry<Position, Herbivore> entry : getHerbivorePosition().entrySet()) {
                Position position = entry.getKey();
                Herbivore herbivore = entry.getValue();
                herbivore.makeMove(position, this);

            }
        }
    }

    public void movePredators(){
        for (Map.Entry<Position,Predator> entry : getPredatorPosition().entrySet()){
            Position position = entry.getKey();
            Predator predator = entry.getValue();
            predator.makeMove(position, this);
        }
    }

    //PRINT
    public void printWorldMap() {
        for (int columns = 1; columns <= getWidthOfMap(); columns++) {
            System.out.println();
            for (int rows = 1; rows <= getHeightOfMap(); rows++) {
                Position position = new Position(columns, rows);
                System.out.print(cells.get(position).toCell() + " ");
            }
        }
    }


}





