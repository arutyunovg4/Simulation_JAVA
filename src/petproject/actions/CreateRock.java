package petproject.actions;

import petproject.GameMap;
import petproject.entity.Rock;

public class CreateRock extends SpawnAction<Rock>{
    @Override
    protected Rock createEntity() {
        return new Rock();
    }

    public CreateRock(GameMap map) {
        super(map,0.7F);
    }
}
