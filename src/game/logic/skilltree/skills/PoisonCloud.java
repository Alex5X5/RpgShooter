package game.logic.skilltree.skills;

public class PoisonCloud extends Skill {

    public PoisonCloud(){
        super("poison", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "I Drücken: (e) Erschafft eine Wolke, welche Gegner vergiftet";
    }

    @Override
    public void unlock(){

    }
}