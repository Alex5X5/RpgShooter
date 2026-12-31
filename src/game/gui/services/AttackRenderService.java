package game.gui.services;

import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.MeleeeAttack;
import game.logic.weapons.attacks.PoisonCloud;

import java.awt.*;
import java.util.ArrayList;

public class AttackRenderService {

    public void renderAttacks(Graphics2D g, ArrayList<Attack> attacks) {
        for (Attack attack : attacks) {
            if (attack instanceof MeleeeAttack attack_) {
                g.setColor(Color.ORANGE);
                g.fillRect((int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
            } else if (attack instanceof PoisonCloud attack_) {
                g.setColor(Color.GREEN);
                g.fillRect((int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getPos().y), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
            }
        }
    }
}
