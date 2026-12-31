package game.gui.services;

import com.google.inject.Inject;
import game.logic.skilltree.SkillTree;
import game.logic.skilltree.SkillTreeNode;
import game.util.CameraService;

import java.awt.*;
import java.awt.image.BufferedImage;

public class SkillTreeRenderService {

    public static final int SKILL_ROW_1 = SkillTree.SKILL_ROW_1;
    public static final int SKILL_ROW_2 = SkillTree.SKILL_ROW_2;
    public static final int SKILL_ROW_3 = SkillTree.SKILL_ROW_3;
    public static final int SKILL_ROW_4 = SkillTree.SKILL_ROW_4;
    public static final int SKILL_ROW_5 = SkillTree.SKILL_ROW_5;
    public static final int SKILL_ROW_6 = SkillTree.SKILL_ROW_6;
    public static final int SKILL_ROW_7 = SkillTree.SKILL_ROW_7;
    public static final int SKILL_COLUMN_1 = SkillTree.SKILL_COLUMN_1;
    public static final int SKILL_COLUMN_2 = SkillTree.SKILL_COLUMN_2;
    public static final int SKILL_COLUMN_3 = SkillTree.SKILL_COLUMN_3;

    private final TextureService textureService;
    private final CameraService cameraService;

    private final int width, height;

    @Inject
    public SkillTreeRenderService(TextureService textureService, CameraService cameraService) {
        this.textureService = textureService;
        this.cameraService = cameraService;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        width = (int) screenSize.getWidth();
        height = (int) screenSize.getHeight();
    }

    public void renderSkillTree(Graphics g, SkillTree tree) {
        renderPaths(g);
        for (SkillTreeNode node : tree.nodes) {
            renderSkillNode(g, node);
        }
    }

    private void renderSkillNode(Graphics g, SkillTreeNode node) {
        BufferedImage image = textureService.skillTextures.get(node.skill.id);
        int x = node.x - TextureService.SKILL_NODE_IMAGE_WIDTH / 2;
        int y = node.y - TextureService.SKILL_NODE_IMAGE_HEIGHT / 2;
        int width = TextureService.SKILL_NODE_IMAGE_WIDTH;
        int height = TextureService.SKILL_NODE_IMAGE_HEIGHT;
        g.drawImage(image, x, y, width, height, null);
        if(!node.unlocked){
            g.setColor(new Color(0,0,0,100));
            g.fillRect(x, y, width, height);
        }
        if(!node.accessible){
            g.setColor(new Color(15,0,0,200));
            g.fillRect(x, y, width, height);
        }
    }

    private void renderPaths(Graphics g) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, cameraService.getScreenWidth(), cameraService.getScreenWidth());

        g.drawLine(SKILL_COLUMN_1, SKILL_ROW_2, SKILL_COLUMN_2, SKILL_ROW_1);
        g.drawLine(SKILL_COLUMN_1, SKILL_ROW_2, SKILL_COLUMN_2, SKILL_ROW_3);
        g.drawLine(SKILL_COLUMN_1, SKILL_ROW_4, SKILL_COLUMN_2, SKILL_ROW_4);
        g.drawLine(SKILL_COLUMN_1, SKILL_ROW_6, SKILL_COLUMN_2, SKILL_ROW_5);
        g.drawLine(SKILL_COLUMN_1, SKILL_ROW_6, SKILL_COLUMN_2, SKILL_ROW_7);

        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_1, SKILL_COLUMN_3, SKILL_ROW_1);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_3, SKILL_COLUMN_3, SKILL_ROW_3);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_4, SKILL_COLUMN_3, SKILL_ROW_3);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_4, SKILL_COLUMN_3, SKILL_ROW_4);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_4, SKILL_COLUMN_3, SKILL_ROW_5);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_5, SKILL_COLUMN_3, SKILL_ROW_5);
        g.drawLine(SKILL_COLUMN_2, SKILL_ROW_7, SKILL_COLUMN_3, SKILL_ROW_7);
    }

}
