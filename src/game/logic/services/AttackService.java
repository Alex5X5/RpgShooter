package game.logic.services;

import game.logic.entities.CombatEntity;
import game.logic.services.interfaces.IAttackService;
import game.logic.weapons.attacks.Attack;

import java.util.HashMap;
import java.util.Map;

/**
 * Verwaltet alle aktiven Angriffe im Spiel und verteilt den Schaden
 * an getroffene Entities. Implementiert das AttackRegistry Interface.
 */
public class AttackService implements IAttackService {

    private final Map<Attack, CombatEntity> attackOwners;

    public AttackService() {
        attackOwners = new HashMap<>();
    }

    public CombatEntity getOwner(Attack attack) {
        return attackOwners.get(attack);
    }
}