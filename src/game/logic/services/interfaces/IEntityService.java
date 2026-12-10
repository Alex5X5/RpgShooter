package game.logic.services.interfaces;

import game.logic.entities.Entity;

import java.util.ArrayList;

//interface, damit Objekte der Unterklassen von Entity keinen Zugriff auf den gesamten EntityManager haben
public interface IEntityService {
    void register(Entity entity);
    void unregister(Entity entity);
    ArrayList<Entity> getInRange(Entity entity, int rangeX, int rangeY);

    boolean collidesWith(Entity entity1, Entity entity2);
    ArrayList<Entity> getEntities();
    ArrayList<Entity> getCollisions(Entity entity);
}
