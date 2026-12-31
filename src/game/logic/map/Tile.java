package game.logic.map;

import game.util.Hitbox;
import game.util.Vector3d;

public class Tile {

    public static int WIDTH = 120;
    public static int HEIGHT = 120;

    public boolean solid;

    public final Vector3d pos;
    public int id;

    public final Hitbox hitbox;

    public Tile(Vector3d pos, int id) {
        this.pos = pos;
        this.id = id;
        this.solid = id < 8;
        this.hitbox = new Hitbox(pos, WIDTH, HEIGHT);
    }
}