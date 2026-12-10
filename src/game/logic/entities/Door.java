package game.logic.entities;

public class Door extends Entity {

    private boolean open;

    public Door(double x, double y) {
        super(x, y, 10, 120);
        this.open = false;
    }

    public boolean isOpen() {
        return open;
    }
}