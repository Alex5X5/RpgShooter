package game.logic.weapons;

import game.logic.entities.CombatEntity;
import game.logic.map.Tile;
import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.MeleeeAttack;

public class MeleeWeapon extends Weapon {

    public MeleeWeapon(String id, int damage, int hitCooldown) {
        super(id, damage, 0, hitCooldown, 800);
    }

    public Attack createAttacK(CombatEntity attacker) {

        double x, y;
        double width, height;

        switch (attacker.direction) {
            case Left : {
                //das Rectangle wird um 90 Grad gedreht, somit werden height und width vertauscht
                height = Tile.HEIGHT;
                width = Tile.WIDTH * 2;
                x = Math.round(attacker.getX() + attacker.getWidth() - width);
                y = Math.round(attacker.getY() + attacker.getHeight() * 0.25 );
                break;
            }
            case Right : {
                //das Rectangle wird um 90 Grad gedreht, somit werden height und width vertauscht
                height = Tile.HEIGHT;
                width = Tile.WIDTH * 2;
                x = Math.round(attacker.getX() + attacker.getWidth());
                y = Math.round(attacker.getY() + attacker.getHeight() * 0.25 );
                break;
            }
            case Up : {
                height = Tile.HEIGHT * 2.0;
                width = Tile.WIDTH;
                x = Math.round(attacker.getX() + attacker.getWidth());
                y = Math.round(attacker.getY() + attacker.getHeight() * 0.25 );

            }
            case Down : {
                height = Tile.HEIGHT * 2.0;
                width = Tile.WIDTH;
                x = Math.round(attacker.getX() + attacker.getWidth());
                y = Math.round(attacker.getY() + attacker.getHeight() * 0.25 );
            }

            default:{
                throw new RuntimeException("can not handle direction" + attacker.direction.toString());
            }
        }

        return new MeleeeAttack(damage, x, y, width, height);
    }
}
