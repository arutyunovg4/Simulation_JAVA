package petproject;


import petproject.entity.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Map {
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

    public List<Coordinates> getlistOfEmptyCoordinates() {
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
        List<Coordinates> coordinatesList = getlistOfEmptyCoordinates();

        return coordinatesList.get((int)(Math.random() * coordinatesList.size()));
    }
}
