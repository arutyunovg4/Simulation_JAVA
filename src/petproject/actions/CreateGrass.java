package petproject.actions;

import petproject.GameMap;
import petproject.entity.Grass;

public class CreateGrass extends SpawnAction<Grass> {
    @Override
    protected Grass createEntity() {
        return new Grass();
    }

    public CreateGrass(GameMap map) {
        super(map, 2.0F);
    }
}
