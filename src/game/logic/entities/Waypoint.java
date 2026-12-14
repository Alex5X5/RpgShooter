package game.logic.entities;

import game.util.Vector3d;

public class Waypoint extends Entity{
    private Player player;
    // Angabe, um zu überprüfen, ob der Waypoint bereits benutzt wurde (sonst wird mehrfach gespeichert)
    private boolean used;

    public Waypoint(Vector3d pos) {
        super(pos, 40, 40);
        used = false;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }
}