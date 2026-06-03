package petproject;

import petproject.actions.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Simulation simulation = new Simulation();
        simulation.start();



//        InputReader reader = new InputReader();
//        int mapSize = reader.inputMapSize();
//        Map map = new Map();
//        map.setSize(mapSize);
//        MapRenderer renderer = new MapRenderer();

//        for(Action action : getListOfInitActions(map)){
//            action.performAnAction(map);
//        }
//
//        List<Coordinates> coordinates = map.getlistOfEmptyCoordinates();
//
//        renderer.render(map);
//        System.out.println(coordinates);
//
//        int a = 213;
//    }
//
//    private static List<Action> getListOfInitActions(Map map) {
//        List<Action> actions = new ArrayList<>();
//        actions.add(new CreateRock(map));
//        actions.add(new CreateTree(map));
//        actions.add(new CreateGrass(map));
//        actions.add(new CreatePredator(map));
//        actions.add(new CreateHerbivore(map));
//        return actions;
    }
}
