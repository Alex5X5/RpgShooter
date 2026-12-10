package game.logic.map;

public class Tile {

    public static int WIDTH = 120;
    public static int HEIGHT = 120;

    public boolean solid;

    public int x, y;
    public int id;

    public Tile(int x, int y, int id) {
        this.x = x;
        this.y = y;
        this.id = id;
    }
}