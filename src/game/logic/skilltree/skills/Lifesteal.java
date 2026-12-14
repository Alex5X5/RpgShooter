package game.logic.skilltree.skills;

public class Lifesteal extends Skill {

    public Lifesteal(){
        super("lifesteal", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Regeneriert Lebenspunkte, wenn Schaden bei Gegnern verursacht wird";
    }

    @Override
    public void unlock(){

    }
}