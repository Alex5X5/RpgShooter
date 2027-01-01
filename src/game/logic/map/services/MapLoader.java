package game.logic.map.services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;

import com.google.gson.Gson;
import game.logic.entities.*;
import game.logic.entities.enemies.Boss;
import game.logic.entities.enemies.Enemy;
import game.logic.entities.enemies.ExplodeEnemy;
import game.logic.entities.enemies.MeleeEnemy;
import game.logic.map.*;
import game.logic.map.data.MapData;
import game.logic.weapons.*;
import game.util.Vector3d;
import game.global.GlobalVariables;

public class MapLoader {

    private final Gson gson;

    //Anzahl an vorhandenen Datensätzen für die Maps
    private final int indexLimit = 10;

    /**
     * Erstellt einen neuen MapLoader mit allen benötigten Referenzen zum Laden und Erzeugen einer Map.
     * Speichert Tile-Größe, Registries, Manager, Eingaben und GamePanel für die spätere Map-Erstellung.
     */
    public MapLoader() {
        gson = new Gson();
    }

    /**
     * Baut die aktuelle Map anhand der geladenen Mapdaten auf.
     * Entfernt alte Entities, behält den Player bei, entfernt Angriffe,
     * spawnt neue Entities und übergibt die TileMap an den TileManager.
     */
    public Map buildMap(int mapIndex) {
        //Mapdaten werden eingeholt
        MapData data = fetchMapData(mapIndex);

        int rows = data.getRows();
        int cols = data.getCols();

        Map map = new Map(rows, cols);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if(data.entityMap[row][col] == 1) {
                    map.player = new Player(new Vector3d(col * Tile.WIDTH, row * Tile.HEIGHT, 0.0), getAvailableWeapons());
                } else {
                    spawnEntity(map, data.entityMap[row][col], new Vector3d(col*Tile.WIDTH, row*Tile.HEIGHT, 0.0));
                }
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Vector3d pos = new Vector3d(col * Tile.WIDTH, row * Tile.HEIGHT, 0.0);
                map.tiles[row][col] = new Tile(pos, data.tileMap[row][col]);
            }
        }

        return map;
    }

    /**
     * Lädt die Mapdaten aus der passenden JSON-Datei.
     * Speichert die Entity-Map und Tile-Map aus der Datei in den entsprechenden Arrays.
     */
    private MapData fetchMapData(int mapIndex) {

        if (mapIndex > indexLimit) {
            mapIndex = indexLimit;
        }

        try {
            //Nächste Datei wird aus der Liste der Dateien entnommen und der Inhalt wird als String gespeichert
            String jsonContent = Files.readString(Path.of("src", "assets", "mapData", "room_" +  GlobalVariables.mapIndex + ".json"));
            return gson.fromJson(jsonContent, MapData.class);
        }  catch (Exception e) {
            //falls ein Fehler auftritt, wird die Fehlermeldung gedruckt
            e.printStackTrace();
            return new MapData();
        }
    }

    private Weapon[] getAvailableWeapons() {
        int mapIndex = GlobalVariables.mapIndex;
        ArrayList<Weapon> weapons = new ArrayList<>();
        weapons.add(new StarterSword());
        if(mapIndex >= 2) {
            weapons.add(new Gun());
        }
        if(mapIndex >= 3) {
            weapons.add(new IronSword());
        }
        if(mapIndex >= 4) {
            weapons.add(new Rifle());
        }
        if(mapIndex >= 5) {
            weapons.add(new MiniGun());
        }
        if(mapIndex >= 6) {
            weapons.add(new ShotGun());
        }
        return weapons.toArray(Weapon[]::new);
    }


    /**
     * Spawnt anhand einer Entity-ID die passende Entity an den angegebenen Koordinaten.
     * Je nach ID werden Spieler, Türen, Waypoints oder verschiedene Gegnertypen erzeugt.
     *
     * @param entityId ID, welche die Art der Entity festlegt
     * @param pos Koordinate, an welcher die Entity gespawnt werden soll
     */
    public void spawnEntity(Map map, int entityId, Vector3d pos) {
        switch(entityId) {
            case 1:
                throw new RuntimeException("can not spawn player");
            case 2:
                map.doors.add(new Door(pos));
                break;
            case 3:
                map.waypoints.add(new Waypoint(pos));
                break;
            case 10:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 11:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 12:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 13:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 14:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 15:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 16:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 20:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 21:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 22:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 23:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 24:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 25:
                map.enemies.add(new MeleeEnemy(pos, 60, 60, 20, 5, 0, 120, 60, 20));
                break;
            case 30:
                map.enemies.add(new ExplodeEnemy(pos, 60, 60, 20));
                break;
            case 31:
                map.enemies.add(new ExplodeEnemy(pos, 30, 30, 30));
                break;
            case 32:
                map.enemies.add(new ExplodeEnemy(pos, 80, 80, 50));
                break;
            case 40:
                map.enemies.add( new Boss(pos, 100, 100, 500, 15, 75, 1250, 5000));
                break;
            default:
                break;
        }
    }
}