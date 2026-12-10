package game.logic.services;

import com.google.inject.Inject;
import game.gui.services.RenderService;
import game.logic.entities.*;
import game.logic.map.Map;
import game.logic.map.Tile;
import game.logic.map.services.MapLoader;
import game.logic.services.interfaces.*;
import game.logic.skilltree.SkillTree;

import java.util.ArrayList;
import java.util.List;

public class GameService implements IGameService, Runnable {

    private final MapLoader mapLoader;

    public Map map;
    public final SkillTree skillTree;

    public ArrayList<Entity> entities;
    public ArrayList<CombatEntity> enemies;
    public ArrayList<Attack> attacks;

    public boolean showDeathScreen;
    public boolean showSkillTreeScreen;

    @Inject
    public GameService(MapLoader mapLoader) {
        this.mapLoader = mapLoader;
        skillTree = new SkillTree();
        entities = new ArrayList<>();
        attacks = new ArrayList<>();
        load();
    }

    private void load() {
        startOver();
    }

    public void start() {
        startLoop(this::moveLoop, 30);
        startLoop(this::tileLoop, 10);
        startLoop(this::enemyLoop, 30);
        startLoop(this::attackLoop, 30);
    }

    private static void startLoop(Runnable action, int frequency) {
        new Thread(
            () ->{
                double timePerFrame = 1000000000.0 / frequency; // Nanosekunden pro Frame
                long lastFrame = System.nanoTime();
                long now;
                while (true) {
                    now = System.nanoTime();
                    if (now - lastFrame >= timePerFrame) {
                        action.run();
                        lastFrame = now;
                    }
                }
            }).start();
    }

    private void moveLoop() {

    }

    private void enemyLoop() {
        for (Entity enemy : enemies) {
            enemy.update();
        }
    }

    private void attackLoop() {
        List<Attack> expired = new ArrayList<>();

        for (Attack attack : attacks) {
            attack.update();
            if(attack.isExpired())
                expired.add(attack);
        }

        for (Attack attack : expired) {
            attacks.remove(attack);
        }
    }

    private void tileLoop() {

    }

    private Player spawnPlayer() {
        return new Player(Tile.WIDTH * 2, Tile.HEIGHT * 2);
    }

    /**
     * Spieler startet komplett von vorne.
     * Wird aufgerufen wenn der Spieler stirbt ohne Speicherpunkt.
     */
    public void startOver() {
        // alten Spieler entfernen und neuen erstellen

        // Map von vorne laden
        map = mapLoader.buildMap();
    }

    /**
     * Spieler wird respawned und sein letzter gespeicherter Fortschritt wird geladen.
     * Wird aufgerufen wenn der Spieler stirbt und einen Speicherpunkt hat.
     */
    public void respawn() {
        map.player = spawnPlayer();
    }

    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / 30; // Nanosekunden pro Frame
        long lastFrame = System.nanoTime();
        long now;

        while (true) {
            now = System.nanoTime();
            if (now - lastFrame >= timePerFrame) {

                //collisionService.checkCollisions();                  // Kollisionen aktualisieren

                for (Entity entity : map.enemies) {
                    entity.update();                           // jede Entity macht ihren Zug
                }

                lastFrame = now;
            }
        }
    }
}
