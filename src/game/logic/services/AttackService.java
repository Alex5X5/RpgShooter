package game.logic.services;

import game.logic.services.interfaces.IAttackService;

/**
 * Verwaltet alle aktiven Angriffe im Spiel und verteilt den Schaden
 * an getroffene Entities. Implementiert das AttackRegistry Interface.
 */
public class AttackService implements IAttackService {

    /** CollisionManager für die Kollisionsprüfung zwischen Angriffen und Entities. */
    private final CollisionService collisionManager;

    /**
     * Erstellt einen neuen AttackManager.
     *
     * @param collisionManager CollisionManager für Kollisionsprüfungen
     * @param registry         EntityRegistry für den Zugriff auf Entities
     * @param tileManager      TileManager für tile-basierte Berechnungen
     */
    public AttackService(CollisionService collisionManager) {
        this.collisionManager = collisionManager;
    }
}