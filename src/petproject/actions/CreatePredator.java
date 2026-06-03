package petproject.actions;

import petproject.Map;
import petproject.entity.Predator;

public class CreatePredator extends SpawnAction<Predator> {

    public CreatePredator(Map map) {
        super(map, 0.3F);
    }

    @Override
    protected Predator createEntity() {
        return new Predator();
    }
}
