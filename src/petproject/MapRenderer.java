package petproject;

import petproject.entity.*;

public class MapRenderer {
    public static final String PREDATOR = "🐺";
    public static final String HERBIVORE = "🐇";
    public static final String TREE = "🌲";
    public static final String ROCK = "🧱";
    public static final String GRASS = "🌿";
    public static final String EMPTY = "🔳";


    public void render(GameMap map){
        for (int x = 0; x < map.getSize() ; x++) {
            for (int y = 0; y < map.getSize(); y++) {
               Coordinates coordinates = new Coordinates(x,y);
                Entity entity = map.getEntity(coordinates);
                switch (entity){
                    case Predator p -> System.out.print(PREDATOR);
                    case Herbivore h -> System.out.print(HERBIVORE);
                    case Tree t -> System.out.print(TREE);
                    case Rock r -> System.out.print(ROCK);
                    case Grass g -> System.out.print(GRASS);
                    case null, default -> System.out.print(EMPTY);
                }
            }
            System.out.println();
        }
    }
}
