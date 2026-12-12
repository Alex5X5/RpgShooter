package game.util.services;

public class PathService {

    public static String assetsPath(String path) {
        return "src/assets/"+path;
    }

    public static String mapDataPath(String path) {
        return assetsPath("mapData/" + path);
    }

    public static String spritePath(String path) {
        return assetsPath("sprites/" + path);
    }
}
