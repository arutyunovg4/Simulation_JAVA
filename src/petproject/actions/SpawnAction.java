package petproject.actions;

import petproject.entity.Entity;
import petproject.Map;

public abstract class SpawnAction <T extends Entity> extends Action {
    protected int countOfEntities;
    public SpawnAction(Map map, Float multiplier){
        countOfEntities = (int) (map.getSize()*multiplier);
    }
    @Override
    public void performAnAction(Map map) {
        for (int rate = 0; rate < countOfEntities ; rate++) {
            map.placeEntity(map.getRandomEmptyCoordinate(),createEntity());
        }
    }
    protected abstract T createEntity();
}
