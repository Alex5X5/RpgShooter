package game.logic.services;

import com.google.inject.Inject;

import game.logic.entities.Entity;
import game.logic.entities.Player;
import game.logic.map.Map;
import game.logic.map.Tile;
import game.util.Hitbox;
import game.util.Vector3d;

/**
 * Verwaltet die Bewegung von Entities auf der Map.
 * Prüft Kollisionen mit Wänden und verhindert das Durchdringen von Tiles.
 * Bietet verschiedene Methoden für spielergesteuerte und automatische Bewegung.
 */
public class MovementService {

    private static final double waterSpeed = 1.1;

    private static final Vector3d TILE_UP_OFFSET = new Vector3d(0.0, -Tile.HEIGHT, 0.0);
    private static final Vector3d TILE_DOWN_OFFSET = new Vector3d(0.0, Tile.HEIGHT, 0.0);
    private static final Vector3d TILE_LEFT_OFFSET = new Vector3d(-Tile.WIDTH, 0.0, 0.0);
    private static final Vector3d TILE_RIGHT_OFFSET = new Vector3d(Tile.WIDTH, 0.0, 0.0);

    @Inject
    public MovementService() {

    }

    /**
     * Bewegt eine beliebige Entity um den angegebenen Versatz.
     * Prüft Kollisionen mit Wänden und Wasser in X- und Y-Richtung getrennt.
     * Aktualisiert Position und Hurtbox der Entity.
     *
     * @param entity Die zu bewegende Entity
     * @param preferredMoveVector Versatz
     */
    public void moveEntity(Entity entity, Vector3d preferredMoveVector, Map map) {

        int playerWidth = (int) entity.getWidth();
        int playerHeight = (int) entity.getHeight();
        double newX = entity.getPos().x + preferredMoveVector.x;
        double newY = entity.getPos().y + preferredMoveVector.y;

        // X-Kollision rechts prüfen
        if (preferredMoveVector.x > 0) {
            double right = newX + playerWidth - 1;
            int tileCol = (int) (right / Tile.WIDTH);
            int tileRowTop = (int) (entity.getPos().y / Tile.HEIGHT);
            int tileRowBottom = (int) ((entity.getPos().y + playerHeight - 1) / Tile.HEIGHT);
            if (isWall(tileRowTop, tileCol, map) || isWall(tileRowBottom, tileCol, map)) {
                newX = tileCol * Tile.WIDTH - playerWidth;
            } else if (isWater(tileRowTop, tileCol, map) || isWater(tileRowBottom, tileCol, map)) {
                newX = newX -waterSpeed;
                if(entity.getPos().x>newX){
                    newX = newX+waterSpeed;
                }
            }
            // X-Kollision links prüfen
        } else if (preferredMoveVector.x < 0) {
            double left = newX;
            int tileCol = (int) (left / Tile.WIDTH);
            int tileRowTop = (int) (entity.getPos().y / Tile.HEIGHT);
            int tileRowBottom = (int) ((entity.getPos().y + playerHeight - 1) / Tile.HEIGHT);
            if (isWall(tileRowTop, tileCol, map) || isWall(tileRowBottom, tileCol, map)) {
                newX = (tileCol + 1) * Tile.WIDTH;
            } else if (isWater(tileRowTop, tileCol, map) || isWater(tileRowBottom, tileCol, map)) {
                newX = newX +waterSpeed;
                if(entity.getPos().x<newX){
                    newX = newX-waterSpeed;
                }
            }
        }

        // Y-Kollision unten prüfen
        if (preferredMoveVector.y > 0) {
            double bottom = newY + playerHeight - 1;
            int tileRow = (int) (bottom / Tile.HEIGHT);
            int tileColLeft = (int) (newX / Tile.WIDTH);
            int tileColRight = (int) ((newX + playerWidth - 1) / Tile.WIDTH);
            if (isWall(tileRow, tileColLeft, map) || isWall(tileRow, tileColRight, map)) {
                newY = tileRow * Tile.HEIGHT - playerHeight;
            } else if (isWater(tileRow, tileColLeft, map) || isWater(tileRow, tileColRight, map)) {
                newY = newY -waterSpeed;
                if(entity.getPos().y>newY){
                    newY = newY+waterSpeed;
                }
            }
            // Y-Kollision oben prüfen
        } else if (preferredMoveVector.y < 0) {
            double top = newY;
            int tileRow = (int) (top / Tile.HEIGHT);
            int tileColLeft = (int) (newX / Tile.WIDTH);
            int tileColRight = (int) ((newX + playerWidth - 1) / Tile.WIDTH);
            if (isWall(tileRow, tileColLeft, map) || isWall(tileRow, tileColRight, map)) {
                newY = (tileRow + 1) * Tile.HEIGHT;
            } else if (isWater(tileRow, tileColLeft, map) || isWater(tileRow, tileColRight, map)) {
                newY = newY +waterSpeed;
                if(entity.getPos().y<newY){
                    newY = newY-waterSpeed;
                }
            }
        }

        entity.getPos().set(newX, newY, 0.0);
    }

    public void moveEntityTest(Entity entity, Vector3d preferredMoveVector, Map map) {

        Vector3d preferredPos = entity.getPos().cpy().add(preferredMoveVector);
        Hitbox preferredHitbox = new Hitbox(preferredPos, entity.getWidth(), entity.getHeight());
        Vector3d newPos = preferredPos.cpy();


        // X-Kollision rechts prüfen
        if (preferredMoveVector.x > 0) {
            Vector3d checkPos = floorToTileGrid(entity.getPos().cpy()).add(TILE_RIGHT_OFFSET);
            Tile tile = getTileAtPos(checkPos, map);
            if (tile.solid) {
                if(preferredHitbox.intersects(tile.hitbox)){
                    tile.hitbox.alignToLeft(preferredHitbox);
                    entity.getPos().set(preferredHitbox.getPos());
                }
            }
        // X-Kollision links prüfen
        } else if (preferredMoveVector.x < 0) {
            Vector3d checkPos = floorToTileGrid(entity.getPos().cpy()).add(TILE_LEFT_OFFSET);
            Tile tile = getTileAtPos(checkPos, map);
            if (tile.solid) {
                if(preferredHitbox.intersects(tile.hitbox)){
                    tile.hitbox.alignToRight(preferredHitbox);
                    entity.getPos().set(preferredHitbox.getPos());
                }
            }
        }

        // Y-Kollision unten prüfen
        if (preferredMoveVector.y > 0) {
            Vector3d checkPos = floorToTileGrid(entity.getPos().cpy()).add(TILE_DOWN_OFFSET);
            Tile tile = getTileAtPos(checkPos, map);
            if (tile.solid) {
                if(preferredHitbox.intersects(tile.hitbox)){
                    tile.hitbox.alignToTop(preferredHitbox);
                    entity.getPos().set(preferredHitbox.getPos());
                }
            }
        // Y-Kollision oben prüfen
        } else if (preferredMoveVector.y < 0) {
            Vector3d checkPos = floorToTileGrid(entity.getPos().cpy()).add(TILE_UP_OFFSET);
            Tile tile = getTileAtPos(checkPos, map);
            if (tile.solid) {
                if(preferredHitbox.intersects(tile.hitbox)){
                    tile.hitbox.alignToBottom(preferredHitbox);
                    entity.getPos().set(preferredHitbox.getPos());
                }
            }
        }

        if (entity instanceof Player player)
            player.setMoving(!preferredPos.idt(player.getPos()));
        System.out.println("old pos:"+entity.getPos());
        entity.setPos(newPos);
        System.out.println("new pos:"+entity.getPos());
    }

    private Vector3d floorToTileGrid(Vector3d pos) {
        int row = (int)Math.floor(pos.x / Tile.HEIGHT);
        int col = (int)Math.floor(pos.y / Tile.HEIGHT);
        return new Vector3d(row * Tile.HEIGHT, col * Tile.WIDTH, 0.0);
    }

    private Tile getTileAtPos(Vector3d pos, Map map) {
        int rowIndex = (int)Math.floor(pos.x / (double)Tile.HEIGHT);
        int colIndex = (int)Math.floor(pos.y / (double)Tile.HEIGHT);
        return map.tiles[rowIndex][colIndex];
    }

    /**
     * Prüft ob ein bestimmtes Tile eine Wand ist.
     * Tiles außerhalb der Map gelten ebenfalls als Wand.
     * Nur Tile-Typ 8 gilt als begehbares Tile.
     *
     * @return true wenn das Tile eine Wand ist, sonst false
     */
    private boolean isWall(int row, int col, Map map) {
        return map.tiles[row][col].solid;
    }

    private boolean isWater(int row, int col, Map map) {
        return map.tiles[row][col].id > 8 && map.tiles[row][col].id <=13 ;
    }
}