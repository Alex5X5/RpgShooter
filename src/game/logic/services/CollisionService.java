package game.logic.services;

import game.logic.entities.Entity;

import java.util.ArrayList;

public class CollisionService {

    private EntityService entityManager;


    public CollisionService(EntityService entityManager) {
        this.entityManager = entityManager;
    }

    public void checkCollisions() {
    }

}