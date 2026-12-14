package game.logic.entities.enemies;

import game.logic.weapons.MeleeWeapon;
import game.util.Vector3d;

public class MeleeEnemy extends Enemy {

    public MeleeEnemy(Vector3d pos, int width, int height, int health, int defense, int verticalRange, int horizontalRange, int damage, int hitCooldown) {
        super(pos, width, height, health, defense, verticalRange, horizontalRange, new MeleeWeapon("", damage, hitCooldown));
    }

}
