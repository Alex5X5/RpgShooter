package game.logic.services;

import game.logic.entities.CombatEntity;
import game.logic.entities.Entity;
import game.logic.services.interfaces.IAttackService;
import game.logic.weapons.attacks.Attack;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.checkerframework.checker.units.qual.A;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Verwaltet alle aktiven Angriffe im Spiel und verteilt den Schaden
 * an getroffene Entities. Implementiert das AttackRegistry Interface.
 */
public class AttackService implements IAttackService {

    private ArrayList<Attack> attacks;
    private HashMap<Attack, ArrayList<CombatEntity>> hitLists;
    private HashMap<Attack, CombatEntity>  owners;

    @Inject
    public AttackService() {
        attacks = new ArrayList<>();
        hitLists = new HashMap<>();
        owners = new HashMap<>();
    }

    public ArrayList<Attack> getAttacks() {
        return attacks;
    }

    public void addAttack(Attack attack, CombatEntity owner) {
        if (attack == null)
            return;
        attacks.add(attack);
        hitLists.put(attack, new ArrayList<>());
        owners.put(attack, owner);
    }

    public void removeAttack(Attack attack) {
        attacks.remove(attack);
        hitLists.remove(attack);
        owners.remove(attack);
    }

    public void updateRunning() {
        List<Attack> toRemove = attacks
            .stream()
            .filter(
                a -> {
                    a.update();
                    return  a.isExpired();
                })
            .toList();
        for(Attack a : toRemove)
            removeAttack(a);
    }

    public void dealDamage(ArrayList<CombatEntity> combatEntities) {

        for (Attack attack : attacks) {
            if (!hitLists.containsKey(attack))
                hitLists.put(attack, new ArrayList<>());
            for (CombatEntity target : combatEntities) {
                if(!attack.canHitTwice)
                    if (hitLists.get(attack).contains(target))
                        continue;
                if (!attack.doesHit(target.getHitbox()))
                    continue;
                if (owners.get(attack) == target)
                    continue;
                System.out.println("attack " + attack +" dealt damage to " + target);
                hitLists.get(attack).add(target);
                target.damage(attack);
                System.out.println("target health is now " + target.getHealth());
            }
        }
    }
}