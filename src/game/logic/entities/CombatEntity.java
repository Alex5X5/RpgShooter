package game.logic.entities;

import game.logic.weapons.Weapon;
import game.util.Direction;
import game.util.Vector;

public class CombatEntity extends Entity {

    public Weapon weapon;
    public double damageModifier;

    public double defense;
    public double health;
    public double maxHealth;

    private boolean isAttacking = false;

    public CombatEntity(double x, double y, int width, int height, Weapon weapon) {
        super(x, y, width, height);
        this.weapon = weapon;
    }

    public double getDamageModifier() {
        return damageModifier;
    }

    public void setHealth(double health) {
        if(health > maxHealth){
            this.health = maxHealth;
        } else if (health < 0) {
            this.health = 0;
        } else {
            this.health = health;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void useWeapon() {
        if (weapon.use()) {
            applyKnockback(weapon.getKnockback());
        }
    }

    protected void applyKnockback(double kb){
        Direction dir = Direction.Down;
        double x = getX();
        double y = getY();
        Vector kbVector = new Vector(x, y, x+getOffsetCoords(dir)[0], y+getOffsetCoords(dir)[1]);
        kbVector.setLength(kb);
        move(kbVector);
    }

    public boolean isAttacking() {
        return isAttacking;
    }

    public boolean isMoving() {
        return !isAttacking;
    }
}
