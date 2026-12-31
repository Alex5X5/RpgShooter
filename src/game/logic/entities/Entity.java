package game.logic.entities;

import game.util.Direction;
import game.util.Hitbox;
import game.util.Vector3d;

/**
 * Abstrakte Basisklasse für alle Entities im Spiel.
 * Enthält grundlegende Eigenschaften wie Position, Größe, Hitbox und Bewegung.
 * Alle spielrelevanten Objekte (Spieler, Gegner, Angriffe etc.) erben von dieser Klasse.
 */
public abstract class Entity {

    /** Standardgeschwindigkeit der Entity. */
    protected double defaultSpeed = 5;

    /** Hurtbox der Entity für Kollisionsprüfungen. */
    protected Hitbox hitbox;

    /** Gibt an ob die Entity tot ist. */
    protected boolean dead;

    /** Z-Ebene für die Rendering-Reihenfolge. */
    protected int z = 1;
    protected int viewRange;

    public Direction direction = Direction.Down;

    /**
     * Erstellt eine neue Entity mit AttackRegistry.
     *
     * @param width          Breite der Entity
     * @param height         Höhe der Entity
     */
    public Entity(Vector3d pos, int width, int height) {
        hitbox = new Hitbox(pos, width, height);
        dead = false;
    }

    /**
     * Gibt die Hitbox der Entity zurück.
     *
     * @return Hitbox der Entity
     */
    public Hitbox getHitbox() {
        return hitbox;
    }


    /**
     * Gibt die Position der Entity zurück.
     *
     * @return Position der Entity
     */
    public Vector3d getPos() {
        return hitbox.getPos();
    }

    public void setPos(Vector3d pos) {
        this.hitbox.setPos(pos);
    }

    /**
     * Gibt die Breite der Entity zurück.
     *
     * @return Breite in Pixeln
     */
    public double getWidth() {
        return hitbox.getWidth();
    }

    /**
     * Gibt die Höhe der Entity zurück.
     *
     * @return Höhe in Pixeln
     */
    public double getHeight() {
        return hitbox.getHeight();
    }

    /**
     * Wird jeden Tick aufgerufen.
     * Wird in Unterklassen überschrieben um Entity-spezifisches Verhalten zu implementieren.
     */
    public void update() {}

    /**
     * Berechnet und gibt die Mittelpunkt-Koordinaten der Entity zurück.
     *
     * @return Array mit X- und Y-Koordinate des Mittelpunkts
     */
    public Vector3d getCenter() {
        return getPos().cpy().add(hitbox.getWidth()/2.0, hitbox.getHeight()/2.0, 0.0);
    }

    /**
     * Berechnet die Richtung zu einem Zielpunkt.
     * Gibt die Richtungskonstante (NORTH, EAST, SOUTH, WEST) zurück
     * die am besten zur Richtung zum Ziel passt.
     *
     * @param relative position des Ziels
     * @return Richtungskonstante
     */
    protected Direction getDirectionTo(Vector3d relative) {
        double xDis = Math.abs(getPos().x - relative.x);
        double yDis = Math.abs(getPos().y - relative.y);
        if (xDis > yDis){
            return (getPos().x - relative.x > 0) ? Direction.Left : Direction.Right;
        } else {
            return (getPos().y - relative.y > 0) ? Direction.Up : Direction.Down;
        }
    }

    /**
     * Gibt den Versatz in X- und Y-Richtung für eine bestimmte Richtung zurück.
     *
     * @param dir Richtungskonstante (NORTH, EAST, SOUTH, WEST)
     * @return Array mit X- und Y-Versatz
     */
    public Vector3d getDirVector(Direction dir) {
        if (dir == Direction.Up) return new Vector3d(-1.0, 0.0, 0.0);
        if (dir == Direction.Down) return new Vector3d(1.0, 0.0, 0.0);
        if (dir == Direction.Left)  return new Vector3d(0.0, -1.0, 0.0);
        return new Vector3d(0.0, 1.0, 0.0);
    }

    /**
     * Gibt an ob die Entity tot ist.
     *
     * @return true wenn die Entity tot ist, sonst false
     */
    public boolean isDead() {
        return dead;
    }
}