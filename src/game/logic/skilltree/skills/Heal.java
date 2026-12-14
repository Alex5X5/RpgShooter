package game.logic.skilltree.skills;

public class Heal extends Skill {

    public Heal(){
        super("heal", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "R Drücken: (e) Heile 15 Lebenspunkte";
    }

    @Override
    public void unlock(){

    }
}