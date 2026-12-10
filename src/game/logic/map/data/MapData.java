package game.logic.map.data;

import java.util.Arrays;

public class MapData {

    public final int[][] entityMap;
    public final int[][] tileMap;

    public final int rows;
    public final int cols;

    public MapData(int[][] entityMap, int[][] tileMap) {
        this.entityMap = entityMap;
        this.tileMap = tileMap;

        rows = tileMap.length;
        cols = Arrays
            .stream(tileMap)
            .map(x ->x.length)
            .min(Integer::compareTo)
            .orElse(tileMap[0].length);
    }
}
