package game.logic.services;

import java.awt.event.KeyEvent;
import java.util.ArrayList;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import game.gui.services.InputService;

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
    private final MovementService movementService;
    private final InputService inputService;
    private final CameraService cameraService;

    public Map map;
    public final SkillTree skillTree;

    public ArrayList<Attack> attacks;

    public boolean showDeathScreen;
    public boolean showSkillScreen;

    @Inject
    public GameService(MapLoader mapLoader, MovementService movementService, InputService inputService, CameraService cameraService) {
        this.mapLoader = mapLoader;
        this.movementService = movementService;
        this.inputService = inputService;
        this.cameraService = cameraService;
        inputService.KeyTypedCallbacks.add(this::onKeyTyped);
        skillTree = new SkillTree();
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
        Vector3d moveVector = new Vector3d(0.0, 0.0, 0.0);
        if (inputService.isKeyPressed(KeyEvent.VK_W)) {
            player.direction = Direction.Up;
            moveVector.add(0.0, -5.0, 0.0);
        }
        if (inputService.isKeyPressed(KeyEvent.VK_S)) {
            player.direction = Direction.Down;
            moveVector.add(0.0, 5.0, 0.0);
        }
        if (inputService.isKeyPressed(KeyEvent.VK_A)) {
            player.direction = Direction.Left;
            moveVector.add(-5.0, 0.0, 0.0);
        }
        if (inputService.isKeyPressed(KeyEvent.VK_D)) {
            player.direction = Direction.Right;
            moveVector.add(5.0, 0.0, 0.0);
        }
        movementService.moveEntity(player, moveVector, map);
    }

    private void onKeyTyped(int key) {
        if (key == KeyEvent.VK_P) {
            showSkillScreen = !showSkillScreen;
        }
        if (key == KeyEvent.VK_K) {
            showDeathScreen = !showDeathScreen;
        }
    }

    private void enemyLoop() {
        map.enemies.removeIf(e -> {
            e.update();
            return e.isDead();
        });
    }

    private void attackLoop() {
        attacks.removeIf(a -> {
            a.update();
            return a.isExpired();
        });

        if (inputService.isKeyPressed(KeyEvent.VK_J)) {
            if (map.player.weapon.use())
                attacks.add(map.player.weapon.createAttack(map.player));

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
