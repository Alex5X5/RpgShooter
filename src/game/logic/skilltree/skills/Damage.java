package game.logic.skilltree.skills;

public class Damage extends Skill {

    public Damage(){
        super("damage1", 25,1500, 2000);
    }

    @Override
    public String getDescription(){ return "Plus 20 Prozent Schaden bei Gegnern";}

    @Override
    public void unlock(){

    }
}