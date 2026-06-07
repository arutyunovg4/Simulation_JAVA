package petproject.entity;


public class Herbivore extends Creature {
    public Herbivore() {
        damage = 1;
        moveSpeed = 1;
        target = Grass.class;
        super.setHP(6);
    }


    @Override
    protected void reduceHPForMove() {
        super.setHP(getHP()-1);
    }

    @Override
    protected void addHPForAttack() {
        super.setHP(getHP()+2);
    }
}
