package game.logic.map;

import game.logic.entities.*;
import game.logic.entities.enemies.Enemy;

import java.util.ArrayList;

public class Map {

    public Tile[][] tiles;
    public final int rows, cols;
    public final double width, height;

    public ArrayList<Waypoint> waypoints;
    public ArrayList<Door> doors;

    public ArrayList<Enemy> enemies;
    public Player player;

    public Map() {
        this(1, 1);
    }

    public Map(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        waypoints = new ArrayList<>();
        doors = new ArrayList<>();
        enemies = new ArrayList<>();
        tiles = new Tile[rows][cols];
        width = Tile.WIDTH * cols;
        height = Tile.HEIGHT * rows;
    }

    public ArrayList<CombatEntity> getCombatEntities() {
        ArrayList<CombatEntity> combatEntities = new ArrayList<>();
        enemies.forEach(e -> combatEntities.add(e));
        combatEntities.add(player);
        return combatEntities;
    }
}
