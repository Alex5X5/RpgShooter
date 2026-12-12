package game.gui.services;

import com.google.inject.Inject;
import game.logic.entities.*;
import game.logic.services.GameService;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class RenderService {

    private final GameService gameService;
    private final TextureService textureService;
    private final MapRenderService mapRenderService;
    private final SkillTreeRenderService skillTreeRenderService;
    private final EntityRenderService entityRenderService;

    private int scale = 1;

    @Inject
    public RenderService(GameService gameService, TextureService textureService, MapRenderService mapRenderService, SkillTreeRenderService skillTreeRenderService, EntityRenderService entityRenderService) {
        this.gameService = gameService;
        this.textureService = textureService;
        this.mapRenderService = mapRenderService;
        this.skillTreeRenderService = skillTreeRenderService;
        this.entityRenderService = entityRenderService;
    }

    public void render(Graphics g) {
        mapRenderService.renderMap(g, gameService.map);

        Graphics2D g2d = (Graphics2D)g;

        renderAttacks(g2d, gameService.attacks);
        entityRenderService.renderEntitties(g2d, gameService.map);

        if (gameService.showDeathScreen) {
            renderDeathScreen(g);
        } else if (gameService.showSkillTreeScreen) {
            skillTreeRenderService.renderSkillTree(g, gameService.skillTree);
        }
    }

    private void renderAttacks(Graphics2D g, ArrayList<Attack> attacks) {

    }

    private void renderDeathScreen(Graphics g) {
        // Halbdurchsichtiger schwarzer Hintergrund
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, 1000, 1000);
        g.drawString("Du bist gestorben", 100, 100);
    }
}
