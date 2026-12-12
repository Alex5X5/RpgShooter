package game.logic.weapons.attacks;

import game.util.Hitbox;

public abstract class Attack {

    private final double damage;
    private double x, y;

    private final Hitbox hitbox;

    public Attack(double damage, double x, double y, double width, double height) {
        this(damage, x, y, new Hitbox(x, y, width, height));
    }

    public Attack(double damage, double x, double y, Hitbox hitbox) {
        this.damage = damage;
        this.x = x;
        this.y = y;
        this.hitbox = hitbox;
    }

    public void setX(double x) {
        this.x = x;
        hitbox.setX(x);
    }

    public void setY(double y) {
        this.y = y;
        hitbox.setY(y);
    }

    public double getDamage() {
        return damage;
    }

    public boolean doesHit(Hitbox other)  {
        return hitbox.intersects(other);
    }
}
