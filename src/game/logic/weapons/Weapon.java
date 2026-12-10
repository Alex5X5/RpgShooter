package game.logic.weapons;

public abstract class Weapon {

    protected final double knockback;

    protected final double damage;

    protected final long attackCooldown;
    protected final long attackDuration;
    protected long lastUsed;

    /**
     * Erstellt eine neue Waffe mit Besitzer, AttackRegistry und TileManager.
     * Initialisiert außerdem den Zeitpunkt der letzten Nutzung und die Standard-Angriffsdauer.
     */
    public Weapon(double damage, double knockback, long attackCooldown, long attackDuration) {
        this.damage = damage;
        this.knockback = knockback;
        this.attackDuration = attackDuration;
        this.attackCooldown = attackCooldown;
        lastUsed = 0;
    }

    public double getKnockback() {
        return knockback;
    }

    public double getDamage(){
        return damage;
    }

    /**
     * Versucht, die Waffe zu benutzen.
     * Prüft den Angriffscooldown, setzt bei erfolgreicher Nutzung den letzten Nutzungszeitpunkt
     * und versetzt den Besitzer für die Angriffsdauer in den Angriffs-Zustand.
     */
    public boolean use() {
        if (onCooldown()){
            return false; //kann nicht benutzt werden
        }

        lastUsed = System.currentTimeMillis();

        return true; //waffe kann benutzt werden
    }

    private boolean onCooldown() {
        return System.currentTimeMillis() - lastUsed < attackCooldown;
    }
}