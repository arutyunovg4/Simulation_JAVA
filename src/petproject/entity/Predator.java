package petproject.entity;

import petproject.Coordinates;
import petproject.GameMap;

import java.util.ArrayList;
import java.util.List;

public class Predator extends Creature {

    public Predator() {
        damage = 1;
        moveSpeed = 2;
        target = Herbivore.class;
        setHP(3);
    }

    @Override
    protected void reduceHPForMove() {
        super.setHP(getHP()-1);
    }

    @Override
    protected void addHPForAttack() {
        super.setHP(getHP()+1);
    }
}
