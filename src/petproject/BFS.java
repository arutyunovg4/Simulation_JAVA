package petproject;

import petproject.entity.Creature;
import petproject.entity.Entity;
import petproject.entity.Grass;

import java.util.*;

public class BFS {
    public static List<Coordinates> findShortestRoute(GameMap map, Coordinates start, Creature creature) {
        Class<? extends Entity> target = creature.getTarget();
        Queue<Coordinates> queue = new LinkedList<>();
        Set<Coordinates> visited = new HashSet<>();
        Map<Coordinates, Coordinates> parents = new HashMap<>();

        queue.add(start);
        visited.add(start);
        parents.put(start, null);


        while (!queue.isEmpty()) {
            Coordinates current = queue.poll();
            if (hasTargetNearby(map, current, target)) {
                return reconstructPath(parents, current);
            }
            for (Coordinates neighbor : map.getNeighborCoordinates(current)) {
                if (!visited.contains(neighbor) && isWalkable(map, neighbor, target)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    parents.put(neighbor, current);
                }
            }
        }


        return Collections.emptyList();
    }

    private static boolean isWalkable(GameMap map, Coordinates coordinate, Class<? extends Entity> target) {
        Entity entity = map.getEntity(coordinate);

        return entity == null || entity instanceof Grass; //|| target.isInstance(entity);
    }

    private static boolean hasTargetNearby(
            GameMap map,
            Coordinates coordinate,
            Class<? extends Entity> target) {

        for (Coordinates neighbor : map.getNeighborCoordinates(coordinate)) {
            if (target.isInstance(map.getEntity(neighbor))) {
                return true;
            }
        }
        return false;
    }

    private static List<Coordinates> reconstructPath(Map<Coordinates, Coordinates> parents, Coordinates target) {
        Coordinates current = target;
        List<Coordinates> path = new ArrayList<>();
        while (parents.get(current) != null) {
            path.addFirst(current);
            current = parents.get(current);
        }
        return path;
    }
}
