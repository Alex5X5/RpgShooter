package game.logic.services;

import game.logic.entities.Entity;
import game.logic.map.Tile;
import game.util.Vector;
import game.util.Vector3d;

/**
 * Verwaltet die Bewegung von Entities auf der Map.
 * Prüft Kollisionen mit Wänden und verhindert das Durchdringen von Tiles.
 * Bietet verschiedene Methoden für spielergesteuerte und automatische Bewegung.
 */
public class MovementService {

    private static final double waterSpeed = 1.1;

    /**
     * Bewegt eine beliebige Entity um den angegebenen Versatz.
     * Prüft Kollisionen mit Wänden und Wasser in X- und Y-Richtung getrennt.
     * Aktualisiert Position und Hurtbox der Entity.
     *
     * @param entity Die zu bewegende Entity
     * @param dx     Versatz in X-Richtung
     * @param dy     Versatz in Y-Richtung
     */
    public void move(Entity entity, double dx, double dy) {

        int tileSize = Tile.WIDTH;
        int playerWidth = (int)entity.getWidth();
        int playerHeight = (int)entity.getHeight();
        double entityX = entity.getPos().x;
        double entityY = entity.getPos().y;
        double newX = entity.getPos().x + dx;
        double newY = entity.getPos().y + dy;

        // X-Kollision rechts prüfen
        if (dx > 0) {
            double right = newX + playerWidth - 1;
            int tileCol = (int) (right / tileSize);
            int tileRowTop = (int) (entityX / tileSize);
            int tileRowBottom = (int) ((entityY + playerHeight - 1) / tileSize);
            if (isWall(tileRowTop, tileCol) || isWall(tileRowBottom, tileCol)) {
                newX = tileCol * tileSize - playerWidth;
            } else if (isWater(tileRowTop, tileCol) || isWater(tileRowBottom, tileCol)) {
                newX = newX - waterSpeed;
                if(entity.getPos().x > newX){
                    newX = newX + waterSpeed;
                }
            }
            // X-Kollision links prüfen
        } else if (dx < 0) {
            double left = newX;
            int tileCol = (int) (left / tileSize);
            int tileRowTop = (int) (entityY / tileSize);
            int tileRowBottom = (int) ((entityY + playerHeight - 1) / tileSize);
            if (isWall(tileRowTop, tileCol) || isWall(tileRowBottom, tileCol)) {
                newX = (tileCol + 1) * tileSize;
            } else if (isWater(tileRowTop, tileCol) || isWater(tileRowBottom, tileCol)) {
                newX = newX +waterSpeed;
                if(entity.getPos().x < newX){
                    newX = newX-waterSpeed;
                }
            }
        }

        // Y-Kollision unten prüfen
        if (dy > 0) {
            double bottom = newY + playerHeight - 1;
            int tileRow = (int) (bottom / tileSize);
            int tileColLeft = (int) (newX / tileSize);
            int tileColRight = (int) ((newX + playerWidth - 1) / tileSize);
            if (isWall(tileRow, tileColLeft) || isWall(tileRow, tileColRight)) {
                newY = tileRow * tileSize - playerHeight;
            } else if (isWater(tileRow, tileColLeft) || isWater(tileRow, tileColRight)) {
                newY = newY -waterSpeed;
                if(entityY>newY){
                    newY = newY+waterSpeed;
                }
            }
            // Y-Kollision oben prüfen
        } else if (dy < 0) {
            double top = newY;
            int tileRow = (int) (top / tileSize);
            int tileColLeft = (int) (newX / tileSize);
            int tileColRight = (int) ((newX + playerWidth - 1) / tileSize);
            if (isWall(tileRow, tileColLeft) || isWall(tileRow, tileColRight)) {
                newY = (tileRow + 1) * tileSize;
            } else if (isWater(tileRow, tileColLeft) || isWater(tileRow, tileColRight)) {
                newY = newY +waterSpeed;
                if(entityY<newY){
                    newY = newY-waterSpeed;
                }
            }
        }


        entity.setPos(new Vector3d(newX, newY, 0));
    }

    /**
     * Bewegt eine Entity anhand eines Vektors.
     *
     * @param entity Entity die bewegt werden soll
     * @param vector Bewegungsvektor mit X- und Y-Versatz
     */
    public void applyVector(Entity entity, Vector vector) {
        move(entity, vector.getOffsetX(), vector.getOffsetY());
    }

    /**
     * Prüft ob ein bestimmtes Tile eine Wand ist.
     * Tiles außerhalb der Map gelten ebenfalls als Wand.
     * Nur Tile-Typ 8 gilt als begehbares Tile.
     *
     * @param row Zeile des Tiles
     * @param col Spalte des Tiles
     * @return true wenn das Tile eine Wand ist, sonst false
     */
    private boolean isWall(int row, int col) {
        return false;
    }

    private boolean isWater(int row, int col) {
        return false;
    }
}