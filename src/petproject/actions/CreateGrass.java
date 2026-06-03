package petproject.actions;

import petproject.Map;
import petproject.entity.Grass;

public class CreateGrass extends SpawnAction<Grass> {
    @Override
    protected Grass createEntity() {
        return new Grass();
    }

    public CreateGrass(Map map) {
        super(map, 1.8F);
    }
}
