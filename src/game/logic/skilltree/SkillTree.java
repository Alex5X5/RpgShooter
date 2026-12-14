package game.logic.skilltree;

import game.logic.skilltree.skills.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SkillTree {

    public static final int SKILL_ROW_1 = 50;
    public static final int SKILL_ROW_2 = 125;
    public static final int SKILL_ROW_3 = 200;
    public static final int SKILL_ROW_4 = 350;
    public static final int SKILL_ROW_5 = 500;
    public static final int SKILL_ROW_6 = 575;
    public static final int SKILL_ROW_7 = 650;
    public static final int SKILL_COLUMN_1 = 350;
    public static final int SKILL_COLUMN_2 = 600;
    public static final int SKILL_COLUMN_3 = 850;

    public ArrayList<SkillTreeNode> nodes;

    public SkillTree() {
        nodes = new ArrayList<>(
                Arrays.asList(
                        new SkillTreeNode(new Damage(), SKILL_COLUMN_1, SKILL_ROW_2),
                        new SkillTreeNode(new Damage2(), SKILL_COLUMN_2, SKILL_ROW_3),
                        new SkillTreeNode(new Critical(), SKILL_COLUMN_2, SKILL_ROW_1),
                        new SkillTreeNode(new Critical2(), SKILL_COLUMN_3, SKILL_ROW_1),
                        new SkillTreeNode(new Earthquake(), SKILL_COLUMN_3, SKILL_ROW_4),
                        new SkillTreeNode(new Defense(), SKILL_COLUMN_1, SKILL_ROW_6),
                        new SkillTreeNode(new Defense2(), SKILL_COLUMN_2, SKILL_ROW_7),
                        new SkillTreeNode(new Heal(), SKILL_COLUMN_2, SKILL_ROW_5),
                        new SkillTreeNode(new Dash(), SKILL_COLUMN_1, SKILL_ROW_4),
                        new SkillTreeNode(new Lifesteal(), SKILL_COLUMN_3, SKILL_ROW_5),
                        new SkillTreeNode(new Parry(), SKILL_COLUMN_3, SKILL_ROW_7),
                        new SkillTreeNode(new PoisonCloud(), SKILL_COLUMN_3, SKILL_ROW_3),
                        new SkillTreeNode(new Speed(), SKILL_COLUMN_2, SKILL_ROW_4))
        );
    }
}