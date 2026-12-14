package game.logic.skilltree.skills;

public class Critical extends Skill {

    public Critical(){
        super("crit1", 12,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "10 prozentige Chance, plus 200 Prozent Schaden zu verursachen";
    }

    @Override
    public void unlock(){

    }
}