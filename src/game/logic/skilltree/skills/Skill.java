package game.logic.skilltree.skills;

import game.global.GlobalVariables;

public abstract class Skill {

    public final String id;

    public final int cost;

    protected boolean unlocked;
    protected boolean accessible;

    protected double cooldown;
    protected double lastUsed;
    protected double duration;

    protected boolean isRunning;

    protected boolean active;

    private boolean mouseHovers;

    /**
     * Erstellt eine neue Ability mit Besitzer, Position, Icon, GamePanel und SkillTree.
     * Initialisiert außerdem Icon-Position, Standardwerte, Label und Mausinteraktion.
     */
    public Skill(String id, int cost, double cooldown, double duration) {
        this.cost = cost;
        this.id = id;
        unlocked = false;
        isRunning = false;
        this.cooldown = cooldown;
        this.duration = duration; //in Millisekunden (wie lange die ability ihre effect() Methode aufrufen kann)
        lastUsed = 1;
        active = false;
    }

    /**
     * Gibt die Beschreibung der Ability zurück.
     * Muss von Unterklassen implementiert werden.
     */
    public abstract String getDescription();

    /**
     * Schaltet die Ability frei.
     * Muss von Unterklassen implementiert werden.
     */
    public abstract void unlock();

    /**
     * Versucht, die Ability zu benutzen.
     * Prüft dabei Cooldown, laufenden Zustand und ob die Ability aktiv nutzbar ist.
     */
    public boolean use() {
        if (GlobalVariables.gameTickTimer - lastUsed < cooldown || isRunning || !active){//wenn sie auf einem cooldown ist, wenn sie schon läuft, wenn sie eine passive ability ist
            return false; //ability kann nicht benutzt werden

        }

        isRunning = true;
        lastUsed = GlobalVariables.gameTickTimer;
        return true;//ability kann benutzt werden
    }

    /**
     * Macht die Ability im SkillTree zugänglich.
     */
    public void setAccessible() {
        accessible = true;
    }

    /**
     * Gibt zurück, ob die Ability aktuell zugänglich ist.
     */
    public boolean isAccessible() {
        return accessible;
    }

    /**
     * Gibt zurück, ob die Ability bereits freigeschaltet wurde.
     */
    public boolean isUnlocked(){
        return unlocked;
    }

    /**
     * Führt den Effekt der Ability aus.
     * Kann von Unterklassen überschrieben werden.
     */
    public void effect(){}

    /**
     * Aktualisiert den Zustand der Ability.
     * Ruft während der Laufzeit den Effekt auf und beendet die Ability nach Ablauf der Dauer.
     */
    public void update(){
        if (GlobalVariables.gameTickTimer - lastUsed < duration){
            effect();
        }
        else if (isRunning){//tick nachdem sie ihre duration überschritten hat
            isRunning = false;
            end();
        }
    }

    /**
     * Beendet die Ability nach Ablauf ihrer Dauer.
     * Kann von Unterklassen überschrieben werden.
     */
    public void end(){}

    /**
     * Gibt zurück, ob es sich um eine aktiv nutzbare Ability handelt.
     */
    public boolean isActiveAbility(){return active;}
}