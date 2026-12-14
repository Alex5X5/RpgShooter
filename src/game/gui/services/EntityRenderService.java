package game.gui.services;

import com.google.inject.Inject;
import game.logic.entities.CombatEntity;
import game.logic.entities.Door;
import game.logic.entities.Player;
import game.logic.entities.Waypoint;
import game.logic.entities.enemies.Enemy;
import game.logic.map.Map;
import game.logic.map.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class EntityRenderService {

    private final TextureService textureService;

    @Inject
    public EntityRenderService(TextureService textureService) {
        this.textureService = textureService;
    }

    public void renderEntitties(Graphics g, Map map) {
        Graphics2D g2d = (Graphics2D)g;
        renderPlayer(g2d, map.player);
        renderEnemies(g2d, map.enemies);
    }

    private void renderPlayer(Graphics2D g2d, Player player) {
        BufferedImage sprite = getPlayerTexture(player);

        int x = (int) Math.round(player.getPos().x -  TextureService.PLAYER_IMAGE_WIDTH / 2.0);
        int y = (int) Math.round(player.getPos().y - TextureService.PLAYER_IMAGE_HEIGHT / 2.0);



        if (sprite != null) {
            g2d.drawImage(sprite, x, y , TextureService.PLAYER_IMAGE_WIDTH, TextureService.PLAYER_IMAGE_HEIGHT, null);
        } else {
            // Fallback: blaues Rechteck wenn kein Sprite vorhanden
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, TextureService.PLAYER_IMAGE_WIDTH, TextureService.PLAYER_IMAGE_HEIGHT);
        }
    }

    private BufferedImage getPlayerTexture(Player player) {
        if (player.isAttacking()) {
            return textureService
                    .playerAttackTextures
                    .get(player.direction)
                    .get(player.weapon.getId()) [player.attackAnimation.getCurrentFrame()];
        } else {
            return textureService
                    .playerMoveTextures
                    .get(player.direction)
                    .get(player.weapon.getId()) [player.walkAnimation.getCurrentFrame()];
        }
    }

    private void renderEnemies(Graphics g, ArrayList<Enemy> enemies) {
        for (Enemy enemy : enemies) {

        }
    }

    private void drawHealthBar(CombatEntity entity) {
        
    }
}
