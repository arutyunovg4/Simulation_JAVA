package petproject.actions;

import petproject.Coordinates;
import petproject.GameMap;
import petproject.entity.Creature;
import petproject.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class MoveCreatureAction extends Action {
    @Override
    public void performAnAction(GameMap map) {

        List<Coordinates> creatureCoords = new ArrayList<>(map.getCoordinatesOfAllCreatures());

        for (Coordinates coordinates : creatureCoords) {
            Entity entity = map.getEntity(coordinates);
            if (entity instanceof Creature creature) {
                Coordinates newCoordinates = creature.makeMove(map, coordinates);
                creature.attack(map, newCoordinates);
            }
        }

    }
}
