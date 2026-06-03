package petproject;

import petproject.actions.*;

import java.util.ArrayList;
import java.util.List;

public class Simulation {

    InputReader reader = new InputReader();
    int mapSize = reader.inputMapSize();
    private final Map map = new Map();
    MapRenderer renderer = new MapRenderer();

    Simulation(){
        map.setSize(mapSize);
    }
    public void start(){
        initWorld();
        renderer.render(map);
    }

    private void initWorld() {
        for(Action action : getListOfInitActions(map)){
            action.performAnAction(map);
        }
    }

    private static List<Action> getListOfInitActions(Map map) {
        List<Action> actions = new ArrayList<>();
        actions.add(new CreateRock(map));
        actions.add(new CreateTree(map));
        actions.add(new CreateGrass(map));
        actions.add(new CreatePredator(map));
        actions.add(new CreateHerbivore(map));
        return actions;
    }
}
