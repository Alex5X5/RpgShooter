package game.gui.services;

import com.google.inject.Inject;
import game.logic.entities.CombatEntity;
import game.logic.entities.Player;
import game.logic.entities.enemies.*;
import game.logic.map.Map;
import game.logic.map.Tile;
import game.util.Vector3d;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class EntityRenderService {

    private final TextureService textureService;

    @Inject
    public EntityRenderService(TextureService textureService) {
        this.textureService = textureService;
    }

    public void renderEntitties(Graphics2D g2d, Map map) {
        renderPlayer(g2d, map.player);
        renderEnemies(g2d, map.enemies);
    }

    private void renderPlayer(Graphics2D g2d, Player player) {
        BufferedImage sprite = getPlayerTexture(player);

        int x = (int) Math.round(player.getPos().x );
        int y = (int) Math.round(player.getPos().y );
        int width = (int) player.getWidth();
        int height = (int) player.getHeight();

        if (sprite != null) {

            final Vector3d spriteOffset = new Vector3d(-165.0, -120.0, 0.0);

            Vector3d drawPos = player
                    .getCenter()
                    .cpy()
                    .add(TextureService.PLAYER_IMAGE_WIDTH / 2.0, TextureService.PLAYER_IMAGE_HEIGHT / 2.0, 0.0)
                    .add(spriteOffset);

            g2d.drawImage(sprite, (int)drawPos.x, (int)drawPos.y , TextureService.PLAYER_IMAGE_WIDTH, TextureService.PLAYER_IMAGE_HEIGHT, null);
            g2d.setColor(Color.BLUE);
            g2d.drawRect(x, y, width, height);
        } else {
            // Fallback: blaues Rechteck wenn kein Sprite vorhanden
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, width, height);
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

    private void renderEnemies(Graphics2D g2d, ArrayList<Enemy> enemies) {
        for (Enemy enemy : enemies) {
            BufferedImage sprite = getEnemyTexture(enemy);

            int x = (int) Math.round(enemy.getPos().x );
            int y = (int) Math.round(enemy.getPos().y );
            int width = (int) enemy.getWidth();
            int height = (int) enemy.getHeight();

            if (sprite != null) {

                final Vector3d spriteOffset = new Vector3d(-165.0, -120.0, 0.0);

                Vector3d drawPos = enemy
                        .getCenter()
                        .cpy()
                        .add(TextureService.ENEMY_IMAGE_WIDTH / 2.0, TextureService.ENEMY_IMAGE_HEIGHT / 2.0, 0.0)
                        .add(spriteOffset);

                g2d.drawImage(sprite, (int)drawPos.x, (int)drawPos.y , TextureService.ENEMY_IMAGE_WIDTH, TextureService.ENEMY_IMAGE_HEIGHT, null);
                g2d.setColor(Color.RED);
                g2d.drawRect(x, y, width, height);
            } else {
                // Fallback: blaues Rechteck wenn kein Sprite vorhanden
                g2d.setColor(Color.RED);
                Vector3d drawPos = enemy
                        .getCenter()
                        .cpy()
                        .add(TextureService.ENEMY_IMAGE_WIDTH / 2.0, TextureService.ENEMY_IMAGE_HEIGHT / 2.0, 0.0);
                g2d.fillRect((int)drawPos.x, (int)drawPos.y , TextureService.ENEMY_IMAGE_WIDTH, TextureService.ENEMY_IMAGE_HEIGHT);
            }
        }
    }

    private BufferedImage getEnemyTexture(Enemy enemy) {
        if (enemy instanceof ExplodeEnemy) {
            if (enemy.isAttacking()) {
                return textureService
                        .exposionEnemyAttackTextures
                        .get(enemy.direction)[enemy.attackAnimation.getCurrentFrame()];
            } else {
                return textureService
                        .exposionEnemyIdleTextures
                        .get(enemy.direction)[enemy.walkAnimation.getCurrentFrame()];
            }
        }
        if (enemy instanceof MeleeEnemy) {
            if (enemy.isAttacking()) {
                return textureService
                        .meeleEnemyAttackTextures
                        .get(enemy.direction)[enemy.attackAnimation.getCurrentFrame()];
            } else if (enemy.isMoving()) {
                return textureService
                        .meeleEnemyMoveTextures
                        .get(enemy.direction)[enemy.walkAnimation.getCurrentFrame()];
            } else {
                return textureService
                        .meeleEnemyIdleTextures
                        .get(enemy.direction)[enemy.walkAnimation.getCurrentFrame()];
            }
        }
        if (enemy instanceof RangedEnemy) {
            if (enemy.isAttacking()) {
                return textureService
                        .rangedEnemyAttackTextures
                        .get(enemy.direction)[enemy.attackAnimation.getCurrentFrame()];
            } else if (enemy.isMoving()) {
                return textureService
                        .rangedEnemyAttackTextures
                        .get(enemy.direction)[enemy.walkAnimation.getCurrentFrame()];
            } else {
                return textureService
                        .rangedEnemyIdleTextures
                        .get(enemy.direction)[enemy.walkAnimation.getCurrentFrame()];
            }
        }
        return null;
    }

    private void drawHealthBar(Graphics2D g, CombatEntity entity) {

        final int WIDTH = 100;
        final int HEIGHT = 6;

        final int screenWidth = 100;
        final int screenHeight = 100;

        double healthPercent = entity.getHealthPercent();
        Vector3d drawPos = entity
                .getCenter()
                .cpy()
                .add(TextureService.ENEMY_IMAGE_WIDTH / 2.0, TextureService.ENEMY_IMAGE_HEIGHT / 2.0, 0.0);

        if(entity instanceof Boss) {
            int loc = 210;
            AffineTransform old = g.getTransform();
            g.setTransform(new AffineTransform());
            //Background
            g.setColor(Color.DARK_GRAY);
            g.fillRect(20, screenHeight+loc, screenWidth +loc*2, 20);

            //Foreground
            g.setColor(Color.RED);
            g.fillRect(22, screenHeight+loc + 2, (int) ((screenWidth +loc*2) * healthPercent), 16);

            //Border
            g.setColor(Color.BLACK);
            g.drawRect(20, screenHeight+loc, screenWidth+loc*2, 20);
            g.setTransform(old);
        } else {
            //Background
            g.setColor(Color.DARK_GRAY);
            g.fillRect((int)drawPos.x, (int)drawPos.y, WIDTH, HEIGHT);

            //Foreground
            g.setColor(getHealthBarColor(healthPercent));
            g.fillRect((int)drawPos.x, (int)drawPos.y, (int) (WIDTH * healthPercent), HEIGHT);

            //Border
            g.setColor(Color.BLACK);
            g.drawRect((int)drawPos.x, (int)drawPos.y, WIDTH, HEIGHT);
        }
    }

    private Color getHealthBarColor(double healthPercent){
        if(healthPercent > 0.5) {
            return Color.GREEN;
        } else if (healthPercent > 0.25) {
            return Color.ORANGE;
        } else {
            return Color.RED;
        }
    }
}
