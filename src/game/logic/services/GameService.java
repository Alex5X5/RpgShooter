package game.logic.services;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import game.gui.inputs.services.InputService;

import game.logic.entities.*;
import game.logic.map.*;
import game.logic.map.services.MapLoader;
import game.logic.services.interfaces.*;
import game.logic.skilltree.SkillTree;
import game.logic.weapons.attacks.Attack;

import game.util.*;

@Singleton
public class GameService implements IGameService {

    private final MapLoader mapLoader;
    private final InputService inputService;
    private final CameraService cameraService;

    public Map map;
    public final SkillTree skillTree;

    public ArrayList<Entity> entities;
    public ArrayList<CombatEntity> enemies;
    public ArrayList<Attack> attacks;

    public boolean showDeathScreen;
    public boolean showSkillScreen;

    @Inject
    public GameService(MapLoader mapLoader, InputService inputService, CameraService cameraService) {
        this.mapLoader = mapLoader;
        this.inputService = inputService;
        this.cameraService = cameraService;
        inputService.KeyTypedCallbacks.add(this::onKeyTyped);
        skillTree = new SkillTree();
        entities = new ArrayList<>();
        enemies = new ArrayList<>();
        attacks = new ArrayList<>();
        showDeathScreen(false);
        showSkillScreen(false);
        startOver();
    }

    public void tick() {
        tileLoop();
        moveLoop();
        enemyLoop();
        attackLoop();
        screenLoop();
    }

    private void moveLoop() {
        Player player = map.player;
        double dx = 0, dy = 0;
        if (inputService.getHeldKeys().contains(KeyEvent.VK_W)) {
            player.direction = Direction.Up;
            dy -= 5;
        }
        if (inputService.getHeldKeys().contains(KeyEvent.VK_S)) {
            player.direction = Direction.Down;
            dy += 5;
        }
        if (inputService.getHeldKeys().contains(KeyEvent.VK_A)) {
            player.direction = Direction.Left;
            dx -= 5;
        }
        if (inputService.getHeldKeys().contains(KeyEvent.VK_D)) {
            player.direction = Direction.Right;
            dx += 5;
        }
        player.getPos().add(dx, dy, 0.0);
        player.setMoving(dx != 0 || dy != 0);
        cameraService.centerTowards(player.getCenter());
    }

    private void onKeyTyped(int key) {
        if (key == KeyEvent.VK_P) {
            showSkillScreen = !showSkillScreen;
        }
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

        if (inputService.getHeldKeys().contains(KeyEvent.VK_J)) {
            if (map.player.weapon.use())
                attacks.add(map.player.weapon.createAttacK(map.player));

        }
    }

    private void tileLoop() {
        for (Tile[] tiles : map.tiles) {
            for (Tile tile : tiles) {
                if (tile.id == 9) {
                    tile.id = 10;
                } else if (tile.id == 10) {
                    tile.id = 9;
                }
            }
        }
    }

    private void screenLoop() {
        cameraService.centerTowards(map.player.getCenter());

    }

    public void showDeathScreen(boolean state) {
        showDeathScreen = state;
    }

    public void showSkillScreen(boolean state) {
        showSkillScreen = state;
    }

    private Player spawnPlayer() {
        return new Player(new Vector3d(Tile.WIDTH * 2, Tile.HEIGHT * 2, 0.0));
    }

    /**
     * Spieler startet komplett von vorne.
     * Wird aufgerufen wenn der Spieler stirbt ohne Speicherpunkt.
     */
    public void startOver() {
        // alten Spieler entfernen und neuen erstellen

        // Map von vorne laden
        map = mapLoader.buildMap();
        cameraService.setWorldSize((int) map.width, (int) map.height);
    }

    /**
     * Spieler wird respawned und sein letzter gespeicherter Fortschritt wird geladen.
     * Wird aufgerufen wenn der Spieler stirbt und einen Speicherpunkt hat.
     */
    public void respawn() {
        map.player = spawnPlayer();
    }
}
