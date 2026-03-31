package entity.statuseffect;

/**
 * Smoke bomb effect that blocks all incoming damage.
 * Duration: 2 turns (current turn + next turn).
 */
public class SmokeBombEffect extends StatusEffect {

    public SmokeBombEffect() {
        super("Smoke Screen", 2);
    }

    @Override
    public int modifyIncomingDamage(int damage) {
        return 0;
    }
}
