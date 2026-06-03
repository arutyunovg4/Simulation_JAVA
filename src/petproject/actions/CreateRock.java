package petproject.actions;

import petproject.Map;
import petproject.entity.Rock;

public class CreateRock extends SpawnAction<Rock>{
    @Override
    protected Rock createEntity() {
        return new Rock();
    }

    public CreateRock(Map map) {
        super(map,0.7F);
    }
}
