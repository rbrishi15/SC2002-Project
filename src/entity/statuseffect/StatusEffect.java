package entity.statuseffect;

import entity.combatant.Combatant;

/**
 * Abstract base class for all status effects that can be applied to combatants.
 */
public abstract class StatusEffect {
    protected String name;
    protected int duration;

    public StatusEffect(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isExpired() {
        return duration <= 0;
    }

    public void tick() {
        duration--;
    }

    public int getAttackModifier() {
        return 0;
    }

    public int getDefenseModifier() {
        return 0;
    }

    public boolean preventsAction() {
        return false;
    }

    public int modifyIncomingDamage(int damage) {
        return damage;
    }

    public void onExpire(Combatant target) {
        // Default: no cleanup needed
    }

    @Override
    public String toString() {
        return name + " (" + duration + " turns remaining)";
    }
}
