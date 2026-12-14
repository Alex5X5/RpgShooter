package game.logic.weapons.attacks;

import game.util.Vector3d;

public class DamageCloud extends Attack {

    public DamageCloud(double damage, double x, double y, double width, double height) {
        super(damage, 0.0, 20, new Vector3d(x, y, 0.0),  width, height);
    }

    public double getX() {
        return hitbox.getX();
    }

    public double getY() {
        return hitbox.getY();
    }

    public double getWidth() {
        return hitbox.getWidth();
    }

    public double getHeight() {
        return hitbox.getWidth();
    }
}
