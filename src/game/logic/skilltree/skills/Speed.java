package game.logic.skilltree.skills;

public class Speed extends Skill {

    public Speed(){
        super("speed", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Plus 100% Geschwindigkeit";
    }

    @Override
    public void unlock(){

    }
}