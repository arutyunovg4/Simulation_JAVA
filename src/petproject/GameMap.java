package petproject;


import petproject.entity.Creature;
import petproject.entity.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class GameMap {
    private final HashMap<Coordinates, Entity> entities = new HashMap<>();
    private int size;

    public void placeEntity(Coordinates coordinates, Entity entity) {
        entities.put(coordinates, entity);
    }


    public Entity getEntity(Coordinates coordinates) {
        return entities.get(coordinates);

    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Coordinates> getListOfEmptyCoordinates() {
        List<Coordinates> coordinates = new ArrayList<>();
        for (int i = 0; i < getSize(); i++) {
            for (int j = 0; j < getSize(); j++) {
                if (!entities.containsKey(new Coordinates(i, j)))
                    coordinates.add(new Coordinates(i, j));
            }
        }
        return coordinates;
    }

    public Coordinates getRandomEmptyCoordinate() {
        List<Coordinates> coordinatesList = getListOfEmptyCoordinates();

        return coordinatesList.get((int)(Math.random() * coordinatesList.size()));
    }
    public ArrayList<Coordinates> getNeighborCoordinates(Coordinates coordinates){
        // 2:2 -> {1:1 1:2 1:3}  {2:1 2:3}  {3:1 3:2 3:1}
        ArrayList<Coordinates> neighbors = new ArrayList<>();
        int x = coordinates.x();
        int y = coordinates.y();


        int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},           {0, 1},
                {1, -1},  {1, 0},  {1, 1}
        };

        for (int[] dir : directions) {
            int newX = x + dir[0];
            int newY = y + dir[1];


            if (newX >= 0 && newX < size && newY >= 0 && newY < size) {
                neighbors.add(new Coordinates(newX, newY));
            }
        }

        return neighbors;
    }

    public void moveEntity(Coordinates from, Coordinates to) {
        Entity entity = entities.get(from);
        if (entity != null) {
            removeEntity(from);
            placeEntity(to, entity);
        }
    }

    public void removeEntity(Coordinates coordinates) {
        entities.remove(coordinates);
    }



    public List<Coordinates> getCoordinatesOfAllCreatures(){
        List<Coordinates> coordinates = new ArrayList<>();
        for(Coordinates coordinate : entities.keySet()){
            if(entities.get(coordinate) instanceof Creature){
                coordinates.add(coordinate);
            }
        }
        return coordinates;
    }
    public int countEntities(Class<? extends Entity> type) {
        int count = 0;

        for (Entity entity : entities.values()) {
            if (type.isInstance(entity)) {
                count++;
            }
        }

        return count;
    }


}

