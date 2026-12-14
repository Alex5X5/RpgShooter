package game.logic.weapons.attacks;

import game.util.Hitbox;
import game.util.Vector3d;

import java.util.Vector;

public abstract class Attack {

    private final double damage;
    private final double armorPierce;
    private Vector3d pos;
    private final int duration; // gibt den Schaden und die Dauer einer Attacke an
    private int timeAlive = 0; //gibt an, wie lange eine Attacke schon aktiv ist

    protected final Hitbox hitbox;

    public Attack(double damage, double armorPierce, int duration, Vector3d pos, double width, double height) {
        this(damage, armorPierce, duration, pos, new Hitbox(pos, width, height));
    }

    public Attack(double damage, double armorPierce, int duration, Vector3d pos, Hitbox hitbox) {
        this.damage = damage;
        this.armorPierce = armorPierce;
        this.duration = duration;
        this.pos = pos;
        this.hitbox = hitbox;
    }

    public void setPos(Vector3d pos) {
        this.pos = pos;
        hitbox.setPos(pos);
    }

    public void update() {
        timeAlive ++;
    }

    public boolean isExpired() {
        return timeAlive >= duration;
    }

    public double getDamage() {
        return damage;
    }

    public double getArmorPierce() {
        return armorPierce;
    }

    public boolean doesHit(Hitbox other)  {
        return hitbox.intersects(other);
    }
}
