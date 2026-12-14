package game.logic.skilltree.skills;

public class Earthquake extends Skill {

    public Earthquake(){
        super("earthquake", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "O Drücken: (e) Große AOE Attacke (Flächenschaden)";
    }

    @Override
    public void unlock(){

    }
}