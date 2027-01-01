package game.logic.weapons.attacks;

import game.util.Vector3d;

public class ExplosionAttack extends Attack {

    public ExplosionAttack(double damage, Vector3d pos, double width, double height) {
        super(damage, 0.0, 1, false, pos, width, height);
    }
}
