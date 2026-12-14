package game.logic.weapons.attacks;

import game.util.Vector3d;

public class MeleeeAttack extends Attack {

    public MeleeeAttack(double damage, Vector3d pos, double width, double height) {
        super(damage, 0.0, 20, pos,  width, height);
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
