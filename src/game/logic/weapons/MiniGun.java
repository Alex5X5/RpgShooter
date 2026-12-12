package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;

public class MiniGun extends Weapon {

    public MiniGun() {
        super("minigun", 8.0, 0, 0, 0);
    }

    @Override
    public Attack createAttacK(CombatEntity attacker) {
        return null;
    }
}