package game.logic.entities;

import game.util.Direction;
import game.util.Hitbox;
import game.util.Vector;

/**
 * Abstrakte Basisklasse für alle Entities im Spiel.
 * Enthält grundlegende Eigenschaften wie Position, Größe, Hitbox und Bewegung.
 * Alle spielrelevanten Objekte (Spieler, Gegner, Angriffe etc.) erben von dieser Klasse.
 */
public abstract class Entity {

    /** Höhe der Entity in Pixeln. */
    protected int height;

    /** Breite der Entity in Pixeln. */
    protected int width;

    /** X-Koordinate der Entity. */
    protected double x;

    /** Y-Koordinate der Entity. */
    protected double y;

    /** Standardgeschwindigkeit der Entity. */
    protected double defaultSpeed = 5;

    /** Hurtbox der Entity für Kollisionsprüfungen. */
    protected Hitbox hurtbox;

    /** Gibt an ob die Entity tot ist. */
    protected boolean dead;

    /** Z-Ebene für die Rendering-Reihenfolge. */
    protected int z = 1;
    protected int viewRange;

    public Direction direction = Direction.Down;

    /**
     * Erstellt eine neue Entity mit AttackRegistry.
     *
     * @param x              X-Koordinate
     * @param y              Y-Koordinate
     * @param width          Breite der Entity
     * @param height         Höhe der Entity
     */
    public Entity(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        hurtbox = new Hitbox(x, y, width, height);
        dead = false;
    }

    /**
     * Gibt die Hurtbox der Entity zurück.
     *
     * @return Hurtbox der Entity
     */
    public Hitbox getHurtbox() { return hurtbox; }

    /**
     * Gibt die Z-Ebene der Entity zurück.
     *
     * @return Z-Ebene
     */
    public int getZ() { return z; }

    /**
     * Setzt die Z-Ebene der Entity.
     *
     * @param z Neue Z-Ebene
     */
    public void setZ(int z) { this.z = z; }

    /**
     * Gibt die X-Koordinate der Entity zurück.
     *
     * @return X-Koordinate
     */
    public double getX() { return x; }

    /**
     * Setzt die X-Koordinate der Entity.
     *
     * @param x Neue X-Koordinate
     */
    public void setX(double x) { this.x = x; }

    /**
     * Gibt die Y-Koordinate der Entity zurück.
     *
     * @return Y-Koordinate
     */
    public double getY() { return y; }

    /**
     * Setzt die Y-Koordinate der Entity.
     *
     * @param y Neue Y-Koordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gibt die Höhe der Entity zurück.
     *
     * @return Höhe in Pixeln
     */
    public double getHeight() { return height; }

    /**
     * Gibt die Breite der Entity zurück.
     *
     * @return Breite in Pixeln
     */
    public double getWidth() { return width; }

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
    public double[] getCenter() {
        double cX = x + width / 2;
        double cY = y + height / 2;
        return new double[]{cX, cY};
    }

    /**
     * Bewegt die Entity anhand eines Vektors.
     *
     * @param vector Bewegungsvektor
     */
    public void move(Vector vector) {
        x += vector.getOffsetX();
        y += vector.getOffsetY();
    }

    /**
     * Berechnet die Richtung zu einem Zielpunkt.
     * Gibt die Richtungskonstante (NORTH, EAST, SOUTH, WEST) zurück
     * die am besten zur Richtung zum Ziel passt.
     *
     * @param targetX X-Koordinate des Ziels
     * @param targetY Y-Koordinate des Ziels
     * @return Richtungskonstante
     */
    protected Direction getDirectionTo(double targetX, double targetY) {
        double xDis = Math.abs(x - targetX);
        double yDis = Math.abs(y - targetY);
        if (xDis > yDis){
            return (x - targetX > 0) ? Direction.Left : Direction.Right;
        } else {
            return (y - targetY > 0) ? Direction.Up : Direction.Down;
        }
    }

    /**
     * Gibt den Versatz in X- und Y-Richtung für eine bestimmte Richtung zurück.
     *
     * @param dir Richtungskonstante (NORTH, EAST, SOUTH, WEST)
     * @return Array mit X- und Y-Versatz
     */
    public int[] getOffsetCoords(Direction dir) {
        if (dir == Direction.Up) return new int[] {0, -1};
        if (dir == Direction.Left)  return new int[] {1, 0};
        if (dir == Direction.Down) return new int[] {0, 1};
        return new int[] {-1, 0};
    }

    /**
     * Gibt an ob die Entity tot ist.
     *
     * @return true wenn die Entity tot ist, sonst false
     */
    public boolean isDead() { return dead; }
}