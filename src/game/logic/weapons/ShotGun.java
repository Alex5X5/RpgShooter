package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;

public class ShotGun extends Weapon {

    public ShotGun(double damage) {
        super("shotgun", damage, 0, 0, 0);
    }

    @Override
    public Attack createAttacK(CombatEntity attacker) {
        return null;
    }
}