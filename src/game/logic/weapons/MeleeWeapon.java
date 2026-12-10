package game.logic.weapons;

public class MeleeWeapon extends Weapon {

    public MeleeWeapon(int damage, int hitCooldown) {
        super(damage, 0, hitCooldown, 800);
    }
}
