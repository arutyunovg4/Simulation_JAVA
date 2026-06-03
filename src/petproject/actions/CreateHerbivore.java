package petproject.actions;

import petproject.Map;
import petproject.entity.Herbivore;

public class CreateHerbivore extends SpawnAction<Herbivore> {

    public CreateHerbivore(Map map) {
        super(map, 0.7F);
    }

    @Override
    protected Herbivore createEntity() {
        return new Herbivore();
    }
}
