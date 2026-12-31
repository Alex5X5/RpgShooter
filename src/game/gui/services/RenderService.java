package game.gui.services;

import java.awt.*;
import java.util.ArrayList;

import com.google.inject.Inject;

import game.logic.entities.*;
import game.logic.services.GameService;
import game.logic.services.interfaces.*;
import game.logic.weapons.attacks.*;

import game.util.*;

public class RenderService {

    private final TextureService textureService;
    private final CameraService cameraService;
    private final MapRenderService mapRenderService;
    private final SkillTreeRenderService skillTreeRenderService;
    private final EntityRenderService entityRenderService;

    private int scale = 1;

    @Inject
    public RenderService(TextureService textureService, CameraService cameraService, MapRenderService mapRenderService, SkillTreeRenderService skillTreeRenderService, EntityRenderService entityRenderService) {
        this.textureService = textureService;
        this.cameraService = cameraService;
        this.mapRenderService = mapRenderService;
        this.skillTreeRenderService = skillTreeRenderService;
        this.entityRenderService = entityRenderService;
    }

    public void render(Graphics g, GameService gameService) {
        Vector3d cameraPos = cameraService.getPos();
        Graphics2D g2d = (Graphics2D)g;
        g2d.translate(-cameraPos.x, -cameraPos.y);
        mapRenderService.renderMap(g2d, gameService.map);
        entityRenderService.renderEntitties(g2d, gameService.map);
        renderAttacks(g2d, gameService.attacks);
        g2d.translate(cameraPos.x, cameraPos.y);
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
                g.fillRect((int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
            } else if (attack instanceof PoisonCloud attack_) {
                g.setColor(Color.GREEN);
                g.fillRect((int) Math.round(attack_.getPos().x), (int) Math.round(attack_.getPos().y), (int) Math.round(attack_.getWidth()), (int) Math.round(attack_.getHeight()));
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
