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
    private final AttackRenderService attackRenderService;

    private int scale = 1;

    @Inject
    public RenderService(TextureService textureService, CameraService cameraService, MapRenderService mapRenderService, SkillTreeRenderService skillTreeRenderService, EntityRenderService entityRenderService, AttackRenderService attackRenderService) {
        this.textureService = textureService;
        this.cameraService = cameraService;
        this.mapRenderService = mapRenderService;
        this.skillTreeRenderService = skillTreeRenderService;
        this.entityRenderService = entityRenderService;
        this.attackRenderService = attackRenderService;
    }

    public void render(Graphics g, GameService gameService) {
        Vector3d cameraPos = cameraService.getPos();
        Graphics2D g2d = (Graphics2D)g;
        g2d.translate(-cameraPos.x, -cameraPos.y);
        mapRenderService.renderMap(g2d, gameService.map);
        entityRenderService.renderEntitties(g2d, gameService.map);
        attackRenderService.renderAttacks(g2d, gameService.getAttacks());
        g2d.translate(cameraPos.x, cameraPos.y);
        if (gameService.showDeathScreen) {
            renderDeathScreen(g);
        } else if (gameService.showSkillScreen) {
            skillTreeRenderService.renderSkillTree(g, gameService.skillTree);
        }
    }

    private void renderDeathScreen(Graphics g) {
        // Halbdurchsichtiger schwarzer Hintergrund
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, 1000, 1000);
        g.drawString("Du bist gestorben", 100, 100);
    }
}
