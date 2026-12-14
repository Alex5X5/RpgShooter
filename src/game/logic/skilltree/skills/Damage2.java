package game.logic.skilltree.skills;

public class Damage2 extends Skill {

    public Damage2(){
        super("damage2", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Plus 30 Prozent Schaden bei Gegnern";
    }

    @Override
    public void unlock(){

    }
}