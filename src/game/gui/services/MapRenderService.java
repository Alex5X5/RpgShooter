package game.gui.services;

import com.google.inject.Inject;
import game.logic.entities.Door;
import game.logic.entities.Waypoint;
import game.logic.map.Map;
import game.logic.map.Tile;

import java.awt.*;
import java.util.ArrayList;

public class MapRenderService {

    private final TextureService textureService;
    private final EntityRenderService entityRenderService;

    public static final int DOOR_WIDTH = 10;
    public static final int DOOR_HEIGHT = Tile.HEIGHT;

    @Inject
    public MapRenderService(TextureService textureService, EntityRenderService entityRenderService) {
        this.textureService = textureService;
        this.entityRenderService = entityRenderService;
    }

    public void renderMap(Graphics g, Map map) {
        for(int row = 0; row < map.rows; row++) {
            for(int col = 0; col < map.cols; col++) {

                Tile tile = map.tiles[row][col];
                g.drawImage(
                        textureService.tileTextures.get(tile.id),
                        tile.x,
                        tile.y,
                        TextureService.TILE_IMAGE_WIDTH,
                        TextureService.TILE_IMAGE_HEIGHT,
                        null
                );
            }
        }

        renderDoors(g, map.doors);
        renderWaypoints(g, map.waypoints);
    }

    private void renderDoors(Graphics g, ArrayList<Door> doors) {
        for(Door door : doors) {
            g.setColor(door.isOpen() ? Color.GREEN : Color.GRAY);
            g.fillRect((int) Math.round(door.getX()), (int) Math.round(door.getY()), 10, 120);
        }
    }

    private void renderWaypoints(Graphics g, ArrayList<Waypoint> waypoints) {
        for(Waypoint waypoint : waypoints) {
            g.setColor(waypoint.isUsed() ? Color.BLUE : Color.RED);
            g.fillRect((int) Math.round(waypoint.getX()), (int) Math.round(waypoint.getY()), DOOR_WIDTH, DOOR_HEIGHT);
        }
    }
}
