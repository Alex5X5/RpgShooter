package game.logic.entities.enemies;

import game.logic.weapons.MeleeWeapon;
import game.logic.weapons.Weapon;
import game.gui.Animation;
import game.util.Vector;
import game.util.Vector3d;

/**
 * Gegner der aus der Ferne schießt und bei Annäherung des Spielers flieht.
 * Hält eine optimale Distanz zum Spieler und schießt in regelmäßigen Abständen.
 */
public class Boss extends Enemy {

    private Animation currentAnimation;  // aktuell abgespielte Lauf-Animation
    private Animation[] animations;      // Lauf-Animationen für alle 4 Richtungen
    private Animation shootAnimation;    // Schuss-Animation (einmalig pro Schuss)
    private boolean isShooting = false;  // ob gerade die Schuss-Animation abläuft
    private boolean isMoving = false;
    private int lastDirection = -1;
    int size = 12; // Größe des Projektils in Pixeln
    private static final int FLEE_RANGE    = 150;  // Abstand unter dem der Gegner flieht
    private static final int ATTACK_RANGE  = 300;  // maximale Schussreichweite
    private static int SHOOT_COOLDOWN = 60;  // Ticks zwischen zwei Schüssen
    private int shootTimer = 0;                    // zählt Ticks seit letztem Schuss

    private Weapon weapon1;
    private Weapon weapon2;
    private int phase;
    private boolean healing = false;
    private int healTime;
    private int waiting = 0;

    public Boss(Vector3d pos, int width, int height, int health, int damage, int defense, int viewRange, int hitCooldown) {
        super(pos, width, height, health, defense, 1000, 1000, new MeleeWeapon("", damage, 10));
        this.hitCooldown = hitCooldown;
        this.defense = defense;
        defaultSpeed = 3;
        pointsOnDeath = 30;
        phase = 1;
        healTime = 300;
    }


    public void setWeapon1(Weapon weapon1) {
        this.weapon1 = weapon1;
    }

    public void setWeapon2(Weapon weapon2) {
        this.weapon2 = weapon2;
    }

    /**
     * Wird jeden Tick aufgerufen.
     * Prüft Tod, aktualisiert Schuss- oder Lauf-Animation.
     */
    @Override
    public void update() {
        super.update();

        if (health < maxHealth/3 && phase == 1) {
            phase = 2;
            healing = true;
            SHOOT_COOLDOWN = 35;
        }

        if (healing) {
            if (waiting > healTime) {
                setHealth(health+400);
                healing = false;
                waiting = 0;
            } else {
                waiting++;
            }
        }
    }

    /**
     * Steuert das Verhalten abhängig von der Distanz zum Spieler:
     * - Zu nah (< FLEE_RANGE): flieht vom Spieler weg
     * - In Reichweite (< ATTACK_RANGE): schießt wenn Cooldown abgelaufen
     * - Zu weit: steht still
     */
    @Override
    protected void handleMovement() {

    }
}