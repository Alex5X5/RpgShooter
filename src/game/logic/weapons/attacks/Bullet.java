package game.logic.weapons.attacks;

import game.logic.entities.Entity;
import game.logic.map.Tile;
import game.util.Direction;
import game.util.Vector3d;

import java.util.ArrayList;

public class Bullet extends Attack {

    private final Entity owner;
    private final Direction direction;

    public Bullet(double damage, double armorPierce, long duration, Vector3d pos, double width, double height, Entity owner) {
        super(damage, armorPierce, duration, false, pos, width, height);
        this.owner = owner;
        this.direction = owner.direction;
    }

    public void move(ArrayList<Tile> tiles) {
        if (isExpired())
            return;
    }
}
