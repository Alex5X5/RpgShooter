package game.gui.services;

import com.google.inject.Inject;
import game.logic.entities.*;
import game.logic.map.Map;
import game.logic.services.GameService;
import game.logic.weapons.attacks.Attack;
import game.logic.weapons.attacks.MeleeeAttack;
import game.logic.weapons.attacks.PoisonCloud;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class RenderService {

    private final TextureService textureService;
    private final MapRenderService mapRenderService;
    private final SkillTreeRenderService skillTreeRenderService;
    private final EntityRenderService entityRenderService;

    private int scale = 1;

    @Inject
    public RenderService(TextureService textureService, MapRenderService mapRenderService, SkillTreeRenderService skillTreeRenderService, EntityRenderService entityRenderService) {
        this.textureService = textureService;
        this.mapRenderService = mapRenderService;
        this.skillTreeRenderService = skillTreeRenderService;
        this.entityRenderService = entityRenderService;
    }

    public void render(Graphics2D g, GameService gameService) {
        mapRenderService.renderMap(g, gameService.map);
        entityRenderService.renderEntitties(g, gameService.map);
        renderAttacks(g, gameService.attacks);
        if (gameService.showDeathScreen) {
            renderDeathScreen(g);
        } else if (gameService.showSkillScreen) {
            skillTreeRenderService.renderSkillTree(g, gameService.skillTree);
        }
    }

    private void renderAttacks(Graphics2D g, ArrayList<Attack> attacks) {
        for (Attack attack : attacks) {
            if (attack instanceof MeleeeAttack attack_) {
                g.setColor(Color.ORANGE);
                g.fillRect((int) Math.round(attack_.getX()), (int) Math.round(attack_.getY()), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
            } else if (attack instanceof PoisonCloud attack_) {
                g.setColor(Color.GREEN);
                g.fillRect((int) Math.round(attack_.getX()), (int) Math.round(attack_.getY()), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
            }
        }
    }

    private void renderDeathScreen(Graphics g) {
        // Halbdurchsichtiger schwarzer Hintergrund
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, 1000, 1000);
        g.drawString("Du bist gestorben", 100, 100);
    }
}
