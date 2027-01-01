package game.logic.services;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import game.global.GlobalVariables;
import game.gui.services.InputService;

import game.logic.entities.*;
import game.logic.map.*;
import game.logic.map.services.MapLoader;
import game.logic.services.interfaces.*;
import game.logic.skilltree.SkillTree;
import game.logic.weapons.StarterSword;
import game.logic.weapons.Weapon;
import game.logic.weapons.attacks.Attack;

import game.util.*;

@Singleton
public class GameService implements IGameService {

    private final MapLoader mapLoader;
    private final ProgressService progressService;
    private final MovementService movementService;
    private final AttackService attackService;
    private final InputService inputService;
    private final CameraService cameraService;

    public Map map;
    public final SkillTree skillTree;

    private HashMap<Attack, ArrayList<Entity>> hitLists;

    public boolean showDeathScreen;
    public boolean showSkillScreen;

    @Inject
    public GameService(MapLoader mapLoader, ProgressService progressService, MovementService movementService, AttackService attackService, InputService inputService, CameraService cameraService) {
        this.mapLoader = mapLoader;
        this.progressService = progressService;
        this.movementService = movementService;
        this.attackService = attackService;
        this.inputService = inputService;
        this.cameraService = cameraService;
        inputService.KeyTypedCallbacks.add(this::onKeyTyped);
        skillTree = new SkillTree();
        showDeathScreen(false);
        showSkillScreen(false);
        startOver();
    }

    public ArrayList<Attack> getAttacks() {
        return attackService.getAttacks();
    }

    private void onKeyTyped(int key) {
        if (key == KeyEvent.VK_P) {
            showSkillScreen = !showSkillScreen;
        } else if (key == KeyEvent.VK_K) {
            map.player.selectPreviousWeapon();
        } else if (key == KeyEvent.VK_L) {
            map.player.selectNextWeapon();
        }
    }

    public void tick() {
        tileLoop();
        mapLoop();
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

    private void enemyLoop() {
        map.enemies.removeIf(e -> {
            e.update();
            return e.isDead();
        });
    }

    private void attackLoop() {
        if (inputService.isKeyPressed(KeyEvent.VK_J)) {
            attackService.addAttack(map.player.useWeapon(), map.player);
        }
        attackService.updateRunning();
        attackService.dealDamage(map.getCombatEntities());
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

    private void mapLoop() {
        if (map.enemies.isEmpty()) {
            map.doors.forEach(d -> d.setOpen(true));
        }

        for (Door door : map.doors) {
            if (door.getHitbox().intersects(map.player.getHitbox())) {
                GlobalVariables.mapIndex ++;
                map = mapLoader.buildMap(GlobalVariables.mapIndex);
            }
        }

        for (Waypoint waypoint : map.waypoints) {
            if (waypoint.getHitbox().intersects(map.player.getHitbox()) && !waypoint.isUsed()) {
                progressService.saveProgress(map);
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
        return new Player(new Vector3d(Tile.WIDTH * 2, Tile.HEIGHT * 2, 0.0), new Weapon[] { new StarterSword() });
    }

    /**
     * Spieler startet komplett von vorne.
     * Wird aufgerufen wenn der Spieler stirbt ohne Speicherpunkt.
     */
    public void startOver() {
        // alten Spieler entfernen und neuen erstellen

        // Map von vorne laden
        GlobalVariables.mapIndex = 1;
        map = mapLoader.buildMap(1);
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
