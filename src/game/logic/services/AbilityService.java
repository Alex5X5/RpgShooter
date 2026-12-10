package game.logic.services;

import game.logic.skilltree.skills.*;

import java.util.*;

public class AbilityService {

    private ArrayList<Skill> unequippedSkills;
    private ArrayList<Skill> equippedSkills;

    public AbilityService() {
        unequippedSkills = new ArrayList<>();
        equippedSkills = new ArrayList<>();
    }

    public boolean unlock (Skill ability, boolean loading) {
        if (equippedSkills.contains(ability)) {
            return false;
        }

        if(ability.isActiveAbility()){
            equip(ability);
        }

        return true;//feedback
    }

    public void equip(Skill ability) {

    }

    public void update (){

        for (Skill ability : equippedSkills){
            if (ability == null){continue;}
            ability.update();
        }
    }

    public void use(int slot){
        equippedSkills.get(slot).use();
    }
}