package petproject.actions;

import petproject.GameMap;
import petproject.entity.Herbivore;

public class CreateHerbivore extends SpawnAction<Herbivore> {

    public CreateHerbivore(GameMap map) {
        super(map, 0.7F);
    }

    @Override
    protected Herbivore createEntity() {
        return new Herbivore();
    }
}
