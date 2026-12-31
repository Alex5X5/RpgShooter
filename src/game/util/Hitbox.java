package game.util;

public class Hitbox {

    private Vector3d pos;
    private double width, height;

    /**
     * Erstellt eine neue Hitbox mit Position, Breite und Höhe.
     */
    public Hitbox(Vector3d pos, double width, double height){
        this.pos = pos;
        this.width = width;
        this.height = height;
    }

    public Vector3d getPos(){
        return pos;
    }

    /**
     * Gibt die X-Position der Hitbox zurück.
     */
    public double getX() {
        return pos.x;
    }

    /**
     * Gibt die Y-Position der Hitbox zurück.
     */
    public double getY() {
        return pos.y;
    }

    public double getTop() {
        return getY();
    }

    public double getBottom() {
        return getY() + height;
    }

    public double getLeft() {
        return getX();
    }

    public double getRight() {
        return getX() + width;
    }

    /**
     * Gibt die Breite der Hitbox zurück.
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gibt die Höhe der Hitbox zurück.
     */
    public double getHeight() {
        return height;
    }

    /**
     * Setzt die Position der Hitbox.
     */
    public void setPos(Vector3d pos_) {
        this.pos.set(pos_);
    }

    public void alignToTop(Hitbox other) {
        other.pos.y = getTop() - other.height;
    }

    public void alignToBottom(Hitbox other) {
        other.pos.y = getBottom();
    }

    public void alignToLeft(Hitbox other) {
        other.pos.x = getLeft() - other.width;
    }

    public void alignToRight(Hitbox other) {
        other.pos.x = getRight();
    }

    /**
     * Prüft, ob sich diese Hitbox mit einer anderen Hitbox überschneidet.
     * Gibt true zurück, wenn sich die beiden Hitboxen berühren oder überlappen.
     */
    public boolean intersects(Hitbox otherHitbox) {
        if (pos.x > otherHitbox.pos.x + otherHitbox.width)
            return false;
        if ( pos.x + width < otherHitbox.pos.x )
            return false;
        if ( pos.y > otherHitbox.pos.y + otherHitbox.height )
            return false;
        if ( pos.y + height < otherHitbox.pos.y) {
            return false;
        }
        return true;
    }
}