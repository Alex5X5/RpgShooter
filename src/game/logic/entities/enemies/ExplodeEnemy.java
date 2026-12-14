package game.logic.entities.enemies;

import game.logic.weapons.ExplodeWeapon;
import game.util.Vector3d;

/**
 * Gegner der sich auf den Spieler zubewegt und explodiert
 * sobald er nah genug ist oder stirbt.
 * Nach dem Auslösen folgt ein Countdown bevor die Explosion stattfindet,
 * damit der Spieler noch reagieren kann.
 */
public class ExplodeEnemy extends Enemy {

    private boolean explodeAnimationDone = false; // ob die Explosions-Animation abgeschlossen ist
    private int lastDirection = -1;
    private boolean isMoving = false;

    private int EXPLODE_DELAY = 80;  // Ticks bis zur Explosion (2 Sek. bei 60 FPS)
    private int BLAST_RADIUS  = 100;  // Radius des Explosionsschadens
    private int EXPLODE_DMG   = 90;  // Schadenswert der Explosion

    private boolean exploded = false;      // ob die Explosion bereits stattgefunden hat
    private int explodeTimer = 0;          // zählt Ticks seit Explosion ausgelöst wurde
    private boolean isExploding = false;   // ob der Countdown läuft

    /**
     * Erstellt einen neuen ExplodeEnemy.
     */
    public ExplodeEnemy(Vector3d pos, int width, int height, double damage) {
        super(pos, width, height,1, 0, 300, 300, new ExplodeWeapon(damage));
        health = 1;
        pointsOnDeath = 3;
    }
}