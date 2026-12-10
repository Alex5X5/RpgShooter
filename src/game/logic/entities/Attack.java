package game.logic.entities;

import java.util.*;

public class Attack extends Entity {
    private final double damage;//schon mit multiplier vom Besitzer multipliziert
    private final int duration; // gibt den Schaden und die Dauer einer Attacke an
    private int timeAlive = 0; //gibt an, wie lange eine Attacke schon aktiv ist
    private final CombatEntity owner; //Referenz auf Verursacher der Attacke, macht 'Rückschlüsse' möglich
    private boolean armorPierce = false;

    public Attack(double x, double y, int width, int height, int duration, CombatEntity owner) {
        super(x, y, width, height);
        this.duration = duration;
        this.damage = owner.weapon.getDamage() * owner.getDamageModifier();//why der Wert ist viel zu hoch, weil der Damage doppelt genommen wird
        this.owner = owner;
    }

    /**
     * Aktualisiert die Attacke und entfernt sie nach Ablauf ihrer Dauer
     */
    public void update() {
        timeAlive ++;

        if (timeAlive >= duration) {
        }
    }

    public void setArmorPierce(boolean pierce){armorPierce = pierce;}
    public boolean getArmorPierce(){return armorPierce;}

    public int getDuration() {
        return duration;
    }

    public boolean isExpired() {
        return timeAlive >= duration;
    }

    public double getDamage() {
        return damage;
    }
}