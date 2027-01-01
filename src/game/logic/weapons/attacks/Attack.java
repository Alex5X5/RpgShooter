package game.logic.weapons.attacks;

import game.logic.entities.Entity;
import game.util.Hitbox;
import game.util.Vector3d;

import java.util.ArrayList;
import java.util.Vector;

public abstract class Attack {

    private final double damage;
    private final double armorPierce;
    private final long duration; // gibt den Schaden und die Dauer einer Attacke an
    private int timeAlive = 0; //gibt an, wie lange eine Attacke schon aktiv ist

    public final boolean canHitTwice;

    protected final Hitbox hitbox;

    public Attack(double damage, double armorPierce, long duration, boolean canHitTwice, Vector3d pos, double width, double height) {
        this(damage, armorPierce, duration, canHitTwice, new Hitbox(pos, width, height));
    }

    public Attack(double damage, double armorPierce, long duration, boolean canHitTwice, Hitbox hitbox) {
        this.damage = damage;
        this.armorPierce = armorPierce;
        this.duration = duration;
        this.canHitTwice = canHitTwice;
        this.hitbox = hitbox;
    }

    public Vector3d getPos() {
        return hitbox.getPos();
    }

    public void setPos(Vector3d pos) {
        hitbox.setPos(pos);
    }

    public double getWidth() {
        return hitbox.getWidth();
    }

    public double getHeight() {
        return hitbox.getHeight();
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

    //public boolean canDamage(Entity entity) {

    //}

    public boolean doesHit(Hitbox other)  {
        return hitbox.intersects(other);
    }
}
