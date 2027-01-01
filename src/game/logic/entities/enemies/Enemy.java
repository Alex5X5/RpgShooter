package game.logic.entities.enemies;

import game.gui.Animation;
import game.logic.entities.*;
import game.logic.weapons.Weapon;
import game.services.interfaces.*;
import game.util.Vector3d;

import java.util.ArrayList;

/**
 * Standardgegner, der den Spieler verfolgt, angreift und bei niedrigem Leben flieht.
 * Erbt von PlayerTypeEntity und besitzt einen eigenen SkillTree sowie Animationen
 * für Laufen, Angreifen und Idle.
 */
public class Enemy extends CombatEntity {

    /** Lauf-Animationen für alle 4 Richtungen (rechts, unten, links, oben). */
    public Animation walkAnimation;

    /** Angriffs-Animationen für alle 4 Richtungen. */
    public Animation attackAnimation;

    /** Angriffs-Animationen für alle 4 Richtungen. */
    public Animation idleAnimation;

    /** Gibt an, ob der Gegner sich gerade bewegt. */
    private boolean isMoving = false;

    /** Gibt an, ob der Gegner gerade angreift. */
    protected boolean isAttacking = false;

    /** Letzte Richtung, um unnötige Animation-Wechsel zu vermeiden. */
    private int lastDirection = -1;

    /** Cooldown zwischen zwei Treffern in Ticks. */
    protected int hitCooldown;

    private final ViewField viewField;
    /** Vertikale Angriffsreichweite. */
    protected int verticalRange;

    /** Horizontale Angriffsreichweite. */
    protected int horizontalRange;

    /** Gibt an, ob der Fluchtmodus aktiv ist. */
    protected boolean fleeMode = false;

    /** Schwellenwert für den Fluchtmodus: 30% der maximalen HP. */
    private static final double FLEE_HEALTH = 0.3;

    public int pointsOnDeath = 0;

    private double healTime = 8;

    private int healCounter = 0;

    protected int attackDelay = 60;

    private boolean healed = false;

    /**
     * Erstellt einen Gegner mit vollständig anpassbaren Werten.
     *
     * @param pos             Position
     * @param width           Breite der Hitbox
     * @param height          Höhe der Hitbox
     * @param health          Maximale Trefferpunkte
     * @param defense         Rüstungswert in Prozent
     * @param verticalRange   Vertikale Angriffsreichweite
     * @param horizontalRange Horizontale Angriffsreichweite
     * @param weapon          Die Waffe die der Gegner verwenden soll
     */
    public Enemy(Vector3d pos, int width, int height, int health, int defense, int verticalRange, int horizontalRange, Weapon weapon) {
        super(pos, width, height, health, weapon);
        walkAnimation = new Animation(1000, 1, true);
        attackAnimation = new Animation(1000, 1, true);
        this.defense = defense;
        this.viewField = new ViewField(getCenter(), verticalRange, horizontalRange);
        this.verticalRange = verticalRange;
        this.horizontalRange = horizontalRange;
        pointsOnDeath = 1;
    }

    @Override
    public void setPos(Vector3d pos) {
        super.setPos(pos);
        viewField.setPosCenteredArround(getCenter());
    }

    /**
     * Aktualisiert den Gegner jeden Tick.
     * Friert ein wenn der SkillTree des Spielers aktiv ist.
     * Verwaltet Tod, Fluchtmodus, Spielererkennung, Bewegung und Animationen.
     */
    @Override
    public void update() {
        //if (player != null && player.getSkillTree() != null && player.getSkillTree().isActive) return;
        super.update();

        if (getHealthPercent() < FLEE_HEALTH) {
            flee();
        }

        handleMovement();

        //if (idleAnimation == null) {
        //    return;
        //}
        //
        //if (isAttacking) {
        //    attackAnimation.update();
        //    if (attackAnimation.isFinished()) {
        //        isAttacking = false;
        //    }
        //} else if (isMoving) {
        //    if (direction != lastDirection) {
        //        currentAnimation = animations[direction];
        //        lastDirection = direction;
        //    }
        //    currentAnimation.update();
        //} else {
        //    idleAnimation.update();
        //}
    }

    /**
     * Steuert Bewegung und Angriff des Gegners.
     * Verfolgt den Spieler, greift in Reichweite an oder flieht bei niedrigem Leben.
     */
    protected void handleMovement() {
        if (fleeMode && !healed) {
            healCounter ++;
            if(healCounter == healTime*120){
                setHealth(getMaxHealth());
                fleeMode = false;
                healed = true;
            }
            return;
        }
    }

    /**
     * Bewegt den Gegner vom Spieler weg und aktualisiert die Laufrichtung.
     */
    private void flee() {
        isAttacking = false;
        isMoving = true;
    }

    /**
     * Richtet den Gegner zum Ziel aus und führt einen Angriff aus.
     *
     * @param targetPlayer Ziel des Angriffs
     */
    protected void tryAttackEntity(CombatEntity targetPlayer) {
        direction = getDirectionTo(targetPlayer.getCenter());
        weapon.use();
    }

    public ArrayList<Entity> getInViewRange(ArrayList<Entity> entities) {
        return new ArrayList<>(
                entities
                    .stream()
                    .filter(e -> viewField.doesSee(e.getHitbox()))
                    .toList());
    }
}