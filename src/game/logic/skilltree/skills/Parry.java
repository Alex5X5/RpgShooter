package game.logic.skilltree.skills;

public class Parry extends Skill {

    public Parry(){
        super("parry", 25,1500, 2000);
    }

    @Override
    public String getDescription() {
        return "Shift drücken: (e) Blockiert die Attacke des Gegners";
    }

    @Override
    public void unlock(){

    }
}