package petproject.entity;

public abstract class Entity {
    private int HP;

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    protected void damage(int hp) {
        HP = HP - hp;
    }

    boolean isAlive() {
        return HP > 0 ;
    }

}
