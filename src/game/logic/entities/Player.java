package game.logic.entities;

import game.logic.weapons.*;
import game.gui.Animation;

import java.util.ArrayList;

/**
 * Repräsentiert den vom Spieler gesteuerten Avatar.
 * Verwaltet Tastatureingaben, Bewegung, Animationen, Angriffe,
 * Skillpunkte und den SkillTree.
 * Erbt von PlayerTypeEntity und erweitert diese um spielerspezifische Logik.
 */
public class Player extends CombatEntity {

    /** Lauf-Animationen für alle 4 Richtungen (rechts, unten, links, oben). */
    private Animation[] walkAnimations;

    /** Angriffs-Animationen für alle 4 Richtungen. */
    private Animation[] attackAnimation;

    /** Gibt an ob gerade eine Angriffsanimation abgespielt wird. */
    private boolean isAnimatingAttack = false;

    /** Aktuell abgespielte Animation. */
    private Animation currentAnimation;

    /** Letzte Richtung, um unnötige Animations-Wechsel zu vermeiden. */
    private int lastDirection = -1;

    private boolean moving = false;
    private boolean press = false;

    private StarterSword starterSword;
    private IronSword ironSword;
    private Gun gun;
    private MiniGun miniGun;
    private ShotGun shotGun;
    private Rifle rifle;
    private ArrayList <Weapon> weapons = new ArrayList<>();
    private int currentEquipCooldown = 0;
    private int equipCooldown = 30;

    /**
     * Erstellt einen neuen Spieler und initialisiert alle Komponenten.
     */
    public Player(int x, int y) {
        super(x, y, 40, 80, new StarterSword());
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

    public void unlockWeapon(int index){
        weapons.clear();
        weapons.add(starterSword);
        if(index >= 2){
            weapons.add(gun);
        }
        if(index >= 3){
            weapons.add(ironSword);
        }
        if(index >= 4){
            weapons.add(rifle);
        }
        if(index >= 5){
            weapons.add(miniGun);
        }
        if(index >= 6){
            weapons.add(shotGun);
        }
        if (!weapons.contains(weapon)) {
            weapon = weapons.get(0);
        }
    }

    public void setMoving(boolean move){
        moving = move;
    }
}