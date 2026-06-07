package petproject.actions;

import petproject.GameMap;
import petproject.entity.Tree;

public class CreateTree extends SpawnAction<Tree>{

    @Override
    protected Tree createEntity() {
        return new Tree();
    }

    public CreateTree(GameMap map) {
        super(map, 0.7F);
    }
}
