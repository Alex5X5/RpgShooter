package game.logic.entities;

import game.logic.weapons.Weapon;
import game.logic.weapons.attacks.Attack;
import game.util.Direction;
import game.util.Vector3d;

public class CombatEntity extends Entity {

    public Weapon weapon;
    public double damageModifier;

    public double defense;
    private double health;
    private double maxHealth;

    private boolean isAttacking = false;

    public CombatEntity(Vector3d pos, int width, int height, double maxHealth, Weapon weapon) {
        super(pos, width, height);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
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
        dead = health <= 0;
    }

    public double getHealth() {
        return health;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public double getHealthPercent() {
        return health / maxHealth;
    }

    public Attack useWeapon() {
        if (weapon.use()) {
            applyKnockback(weapon.getKnockback());
            return weapon.createAttack(this);
        }
        return null;
    }

    public void damage(Attack attack) {
        double damage = attack.getDamage();
        damage = damage - damage * (defense / 100.0);
        System.out.println("damaging " + this + " for " + damage + " damage" );
        if (damage > 0)
            setHealth(health - damage);
    }

    protected void applyKnockback(double kb){
        Direction dir = Direction.Down;
        Vector3d kbVector = getDirVector(dir).sub(getPos());
        kbVector.nor().scl(kb);
        this.getPos().add(kbVector);
    }

    public boolean isAttacking() {
        return isAttacking;
    }

    public boolean isMoving() {
        return !isAttacking;
    }
}
