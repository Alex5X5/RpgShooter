package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;

public class Rifle extends Weapon {

    public Rifle() {
        super("rifle", 100.0, 0, 0, 0);
    }

    @Override
    public Attack createAttacK(CombatEntity attacker) {
        return null;
    }
}