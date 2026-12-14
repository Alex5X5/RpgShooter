package game.logic.skilltree.skills;

public class Defense extends Skill {

    public Defense(){
        super("defense1", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Erhaltener Schaden wird um 15 Prozent verringert";
    }

    @Override
    public void unlock(){

    }
}