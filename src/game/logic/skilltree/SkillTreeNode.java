package game.logic.skilltree;

import game.logic.skilltree.skills.*;

public class SkillTreeNode {

    public Skill skill;
    public int x, y, width, height;
    public boolean accessible = false, unlocked = false;

    public SkillTreeNode(Skill skill, int x, int y) {
        this.skill = skill;
        this.x = x;
        this.y = y;
    }
}
