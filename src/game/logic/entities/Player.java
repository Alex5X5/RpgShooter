package game.logic.entities;

import game.logic.weapons.*;
import game.gui.Animation;
import game.util.Vector3d;

import java.util.ArrayList;

/**
 * Repräsentiert den vom Spieler gesteuerten Avatar.
 * Verwaltet Tastatureingaben, Bewegung, Animationen, Angriffe,
 * Skillpunkte und den SkillTree.
 * Erbt von PlayerTypeEntity und erweitert diese um spielerspezifische Logik.
 */
public class Player extends CombatEntity {

    /** Lauf-Animationen für alle 4 Richtungen (rechts, unten, links, oben). */
    public Animation walkAnimation;

    /** Angriffs-Animationen für alle 4 Richtungen. */
    public Animation attackAnimation;

    /** Gibt an ob gerade eine Angriffsanimation abgespielt wird. */
    private boolean isAnimatingAttack = false;

    /** Letzte Richtung, um unnötige Animations-Wechsel zu vermeiden. */
    private int lastDirection = -1;

    public int skillPoints = 0;

    private boolean moving = false;
    private boolean press = false;

    private final Weapon[] avaliableWeapons;
    private int currentWeaponIndex = 0;

    /**
     * Erstellt einen neuen Spieler und initialisiert alle Komponenten.
     */
    public Player(Vector3d pos, Weapon[] avaliableWeapons) {
        super(pos, 40, 80, 100.0, avaliableWeapons[0]);
        this.avaliableWeapons = avaliableWeapons;
        attackAnimation = new Animation(8, 3, false);
        walkAnimation = new Animation(15, 3, true);
    }

    public void selectNextWeapon() {
        currentWeaponIndex ++;
        if(currentWeaponIndex >= avaliableWeapons.length)
            currentWeaponIndex = 0;
        equipWeapon();
    }

    public void selectPreviousWeapon() {
        currentWeaponIndex ++;
        if(currentWeaponIndex >= avaliableWeapons.length)
            currentWeaponIndex = 0;
        equipWeapon();
    }

    private void equipWeapon() {
        this.weapon = avaliableWeapons[currentWeaponIndex];
    }

    /**
     * Setzt eine neue Waffe und lädt die dazugehörigen Animationen neu.
     *
     * @param newWeapon Neue Waffe des Spielers
     */
    public void setWeapon(Weapon newWeapon) {
        this.weapon = newWeapon;
    }
    /**
     * Aktualisiert den Spieler jeden Tick.
     * Verarbeitet SkillTree-Eingaben, Bewegung, Tod, Animationen,
     * Angriffe und das Benutzen von Fähigkeiten.
     */
    public void update() {
    }

    public void setMoving(boolean move){
        moving = move;
    }
}