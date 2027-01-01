package game.logic.weapons.attacks;

import game.util.Vector3d;

public class MeleeeAttack extends Attack {

    public MeleeeAttack(double damage, Vector3d pos, double width, double height) {
        super(damage, 0.0, 20, false, pos,  width, height);
    }
}
