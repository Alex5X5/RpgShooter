package game.logic.entities.enemies;

import game.logic.weapons.MeleeWeapon;

public class MeleeEnemy extends Enemy {

    public MeleeEnemy(int x, int y, int width, int height, int health, int defense, int verticalRange, int horizontalRange, int damage, int hitCooldown) {
        super(x, y, width, height, health, defense, verticalRange, horizontalRange, new MeleeWeapon("", damage, hitCooldown));
    }

}
