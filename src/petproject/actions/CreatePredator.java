package petproject.actions;

import petproject.GameMap;
import petproject.entity.Predator;

public class CreatePredator extends SpawnAction<Predator> {

    public CreatePredator(GameMap map) {
        super(map, 0.3F);
    }

    @Override
    protected Predator createEntity() {
        return new Predator();
    }
}
