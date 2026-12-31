package game.logic.map.data;

import java.util.Arrays;

public class MapData {

    public int[][] entityMap;
    public int[][] tileMap;

    public int rows;
    public int cols;

    public MapData() {
        this.entityMap = new int[1][0];
        this.tileMap = new int[1][0];
    }

    public int getRows() {
        return tileMap.length;
    }

    public int getCols() {
        return Arrays
            .stream(tileMap)
            .map(x ->x.length)
            .min(Integer::compareTo)
            .orElse(tileMap[0].length);
    }
}
