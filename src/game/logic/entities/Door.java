package game.logic.entities;

import game.util.Vector3d;

public class Door extends Entity {

    private boolean open;

    public Door(Vector3d pos) {
        super(pos, 10, 120);
        this.open = false;
    }

    public void setOpen(boolean state) {
        open = state;
    }

    public boolean isOpen() {
        return open;
    }
}