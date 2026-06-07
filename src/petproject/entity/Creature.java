package petproject.entity;

import petproject.BFS;
import petproject.Coordinates;
import petproject.GameMap;

import java.util.List;

public abstract class Creature extends Entity {

    protected Class<? extends Entity> target;
    protected int moveSpeed;
    protected int damage;

    protected abstract void reduceHPForMove();
    protected abstract void addHPForAttack();

    public Class<? extends Entity> getTarget() {
        return target;
    }


    public Coordinates makeMove(GameMap map, Coordinates currentCoordinate) {
        reduceHPForMove();

        if (!isAlive()) {
            map.removeEntity(currentCoordinate);
            return currentCoordinate;
        }

        List<Coordinates> path = BFS.findShortestRoute(map, currentCoordinate, this);

        if (!path.isEmpty()) {
            Coordinates coordinatesToMove = path.get(Math.min(moveSpeed - 1, path.size() - 1));
            map.moveEntity(currentCoordinate, coordinatesToMove);
            return coordinatesToMove;
        }

        return currentCoordinate;
    }


    public void attack(GameMap map, Coordinates coordinates) {

        for (Coordinates neighbor : map.getNeighborCoordinates(coordinates)) {

            if (target.isInstance(map.getEntity(neighbor))) {
                Entity targetEntity = map.getEntity(neighbor);
                targetEntity.damage(this.damage);
                this.addHPForAttack();
                if (!targetEntity.isAlive()) {
                    map.removeEntity(neighbor);
                }
                return;
            }
        }
    }
}
