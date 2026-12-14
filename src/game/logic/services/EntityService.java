package game.logic.services;

import game.logic.services.interfaces.IEntityService;
import game.logic.entities.Entity;
import game.logic.entities.ViewBox;

import java.util.ArrayList;
import java.util.Arrays;


public class EntityService implements IEntityService {
    private ArrayList<Entity> entities;
    private CollisionService collisionManager;

    public EntityService(CollisionService collisions) {
        entities = new ArrayList<>();
        collisionManager = collisions;
    }

    public void setCollsisons(CollisionService collisionManager) {this.collisionManager = collisionManager;}//temporär bis ihr euer Zeug gefixt habt

    @Override
    public synchronized void register(Entity entity) {
        if (entity != null && !entities.contains(entity)) {
            entities.add(entity);
        }
    }

    @Override
    public synchronized void unregister(Entity entity) {
        entities.remove(entity);
    }

    //damit die eigentliche Liste nicht von anderen Klassen bearbeitet werden kann
    public synchronized ArrayList<Entity> getEntities() {
        return new ArrayList<>(entities);
    }

    //gibt alle game.entities zurück, die im sichtfeld von entity sind
    public synchronized ArrayList<Entity> getInRange(Entity entity, int rangeX, int rangeY){
        ViewBox viewBox = new ViewBox(entity.getCenter().x - rangeX/2, entity.getCenter().y -rangeY/2, rangeY, rangeX);//viewBox wird zentriert
        collisionManager.checkCollisions();//collisions werden geupdatet, da die viewbox am anfang nicht da war | könnte das gameplay langsamer machen

        entities.remove(viewBox);//view box wieder entfernen

        return new ArrayList<>();
    }

    public boolean collidesWith(Entity entity1, Entity entity2) {
        return false;
    }

    public ArrayList<Entity> getCollisions(Entity entity) {
        return new ArrayList<>();
    }
}