package game.logic.skilltree.skills;

public class Crit extends Skill {

    public Crit(){
        super("crit", 25,1500, 2000);
    }

    @Override
    public String getDescription(){ return "15 prozentige Chance, plus 350 Prozent Schaden zu verursachen";}

    @Override
    public void unlock(){

    }
}