package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.ExplosionAttack;

public class ExplodeWeapon extends Weapon {

    public ExplodeWeapon(double damage) {
        super("", damage, 0, 0, 0);
    }


    @Override
    public Attack createAttacK(CombatEntity attacker) {
        return new ExplosionAttack(
                damage,
                attacker.getCenter(),
                100,
                100);
    }
}