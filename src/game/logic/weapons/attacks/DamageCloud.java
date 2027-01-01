package game.logic.weapons.attacks;

import game.util.Vector3d;

public class DamageCloud extends Attack {

    public DamageCloud(double damage, double x, double y, double width, double height) {
        super(damage, 0.0, 20, true, new Vector3d(x, y, 0.0),  width, height);
    }
}
