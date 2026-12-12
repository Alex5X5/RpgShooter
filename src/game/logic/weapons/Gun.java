package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;

public class Gun extends Weapon {
    public Gun () {
        super("gun", 16, 2, 5, 750);
    }

    @Override
    public Attack createAttacK(CombatEntity attacker) {
        return null;
    }
}