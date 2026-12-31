package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.map.Tile;
import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.MeleeeAttack;
import game.util.Vector3d;

public class MeleeWeapon extends Weapon {

    public MeleeWeapon(String id, int damage, int hitCooldown) {
        super(id, damage, 0, hitCooldown, 800);
    }

    public Attack createAttack(CombatEntity attacker) {

        double width, height;
        Vector3d pos;

        switch (attacker.direction) {
            case Up : {
                height = Tile.HEIGHT;
                width = Tile.WIDTH * 0.5;
                pos = attacker.getCenter().sub(width * 0.5, height,0.0);
                break;
            }
            case Down : {
                height = Tile.HEIGHT;
                width = Tile.WIDTH * 0.5;
                pos = attacker.getCenter().sub(width * 0.5, 0.0,0.0);
                break;
            }
            case Left : {
                //das Rectangle wird um 90 Grad gedreht, somit werden height und width vertauscht
                height = Tile.HEIGHT * 0.5;
                width = Tile.WIDTH;
                pos = attacker.getCenter().sub(width, height * 0.5,0.0);
                break;
            }
            case Right : {
                //das Rectangle wird um 90 Grad gedreht, somit werden height und width vertauscht
                height = Tile.HEIGHT * 0.5;
                width = Tile.WIDTH;
                pos = attacker.getCenter().sub(0.0, height * 0.5,0.0);
                break;
            }
            default:{
                throw new RuntimeException("can not handle direction" + attacker.direction.toString());
            }
        }

        return new MeleeeAttack(damage, pos, width, height);
    }
}
