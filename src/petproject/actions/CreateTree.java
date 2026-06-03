package petproject.actions;

import petproject.Map;
import petproject.entity.Tree;

public class CreateTree extends SpawnAction<Tree>{

    @Override
    protected Tree createEntity() {
        return new Tree();
    }

    public CreateTree(Map map) {
        super(map, 0.7F);
    }
}
