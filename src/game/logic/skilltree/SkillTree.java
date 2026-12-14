package game.logic.skilltree;

import game.logic.skilltree.skills.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SkillTree {

    public static final int SKILL_ROW_1 = 50;
    public static final int SKILL_ROW_2 = 200;
    public static final int SKILL_ROW_3 = 350;
    public static final int SKILL_ROW_4 = 500;
    public static final int SKILL_ROW_5 = 650;
    public static final int SKILL_COLUMN_1 = 350;
    public static final int SKILL_COLUMN_2 = 600;
    public static final int SKILL_COLUMN_3 = 850;

    public ArrayList<SkillTreeNode> nodes;

    public SkillTree() {
        nodes = new ArrayList<SkillTreeNode>(
                Arrays.asList(
                        new SkillTreeNode(new Crit(), SKILL_COLUMN_2, SKILL_ROW_1),
                        new SkillTreeNode(new Crit(), SKILL_COLUMN_2, SKILL_ROW_1))
        );
    }
}