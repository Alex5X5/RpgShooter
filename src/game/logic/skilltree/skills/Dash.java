package game.logic.skilltree.skills;

public class Dash extends Skill {

    public Dash(){
        super("dash", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Leertaste drücken: (e) Schnelle Bewegung nach vorne";
    }

    @Override
    public void unlock(){

    }
}