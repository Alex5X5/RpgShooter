package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.Bullet;

public class Gun extends Weapon {
    public Gun () {
        super("gun", 16, 2, 5, 750);
    }

    @Override
    public Attack createAttack(CombatEntity attacker) {
        return new Bullet(
                damage,
                0,
                attackDuration,
                attacker.getCenter().add(0.0, -11, 0.0),
                5,
                5,
                attacker);
    }
}