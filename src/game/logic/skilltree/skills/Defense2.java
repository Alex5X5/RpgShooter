package game.logic.skilltree.skills;

public class Defense2 extends Skill {

    public Defense2(){
        super("defense2", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Erhaltener Schaden wird um 35 Prozent verringert";
    }

    @Override
    public void unlock(){

    }
}