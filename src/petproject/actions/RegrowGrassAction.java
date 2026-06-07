package petproject.actions;

import petproject.GameMap;
import petproject.entity.Grass;

public class RegrowGrassAction extends Action {
    private static final float MIN_GRASS_MULTIPLIER = 1.0F;
    private static final float MULTIPLIER_TO_SPAWN = 1.4F;

    public void performAnAction(GameMap map) {
        if ((map.countEntities(Grass.class) < map.getSize() * MIN_GRASS_MULTIPLIER)) {
            CreateGrass createGrass = new CreateGrass(map);
            for (int i = 0; i < map.getSize() * MULTIPLIER_TO_SPAWN; i++) {
                map.placeEntity(map.getRandomEmptyCoordinate(), createGrass.createEntity());
            }
        }
    }

}
