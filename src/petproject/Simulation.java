package petproject;

import petproject.actions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Simulation {

    private final GameMap map = new GameMap();
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private final Scanner scanner = new Scanner(System.in);
    private final InputReader reader = new InputReader();
    private final MapRenderer renderer = new MapRenderer();
    int mapSize = reader.inputMapSize();
    private int turnCount;

    Simulation() {
        map.setSize(mapSize);
        this.initActions = getListOfInitActions(map);
        this.turnActions = getListOfTurnActions();
    }

    private static List<Action> getListOfInitActions(GameMap map) {
        List<Action> actions = new ArrayList<>();
        actions.add(new CreateRock(map));
        actions.add(new CreateTree(map));
        actions.add(new CreateGrass(map));
        actions.add(new CreatePredator(map));
        actions.add(new CreateHerbivore(map));
        return actions;
    }

    private static List<Action> getListOfTurnActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new MoveCreatureAction());
        actions.add(new RegrowGrassAction());
        return actions;
    }


    public void start() {
        initWorld();
        renderer.render(map);
        while (true) {
            System.out.println("Press Enter for next round");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("q")) {
                break;
            }
            System.out.println("Step number:" + turnCount++);
            nextTurn();
            renderer.render(map);

        }
        scanner.close();

    }

    private void initWorld() {
        for (Action action : initActions) {
            action.performAnAction(map);
        }
    }


    private void nextTurn() {
        for (Action action : turnActions) {
            action.performAnAction(map);
        }
    }
}
