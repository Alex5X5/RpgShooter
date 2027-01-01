package game.logic.services;

import com.google.gson.Gson;
import com.google.inject.Inject;
import game.global.GlobalVariables;
import game.logic.map.Map;
import game.logic.map.data.MapData;
import game.logic.map.services.MapLoader;
import game.logic.progress.ProgressData;

import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;


public class ProgressService {

    private final Gson gson;

    private final MapLoader mapLoader;

    private int currentSavingIndex = 1;

    @Inject
    public ProgressService(MapLoader mapLoader) {
        this.mapLoader = mapLoader;
        gson = new Gson();
    }

    public void saveProgress(Map map) {
        ProgressData data = new ProgressData();
        data.mapIndex = GlobalVariables.mapIndex;
        data.skillPoints = map.player.skillPoints;
        currentSavingIndex++;
    }

    public Map loadProgress() {
        ProgressData data = loadProgressData();
        Map map = mapLoader.buildMap(data.mapIndex);
        return map;
    }

    private ProgressData loadProgressData() {
        try {
            //Nächste Datei wird aus der Liste der Dateien entnommen und der Inhalt wird als String gespeichert
            String jsonContent = Files.readString(Path.of("src", "data", "progressdata", "save_" +  (currentSavingIndex - 1) + ".json"));
            return gson.fromJson(jsonContent, ProgressData.class);
        }  catch (Exception e) {
            //falls ein Fehler auftritt, wird die Fehlermeldung gedruckt
            e.printStackTrace();
            return new ProgressData();
        }
    }

    private void saveProgressData(ProgressData data) {
        try {
            String jsonContent = gson.toJson(data);
            FileWriter fileWriter = new FileWriter("src/data/progressdata/save_" + currentSavingIndex + ".json");
            fileWriter.write(jsonContent);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}