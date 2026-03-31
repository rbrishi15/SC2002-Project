package entity.statuseffect;

/**
 * Stun effect that prevents a combatant from acting.
 * Duration: 2 turns (current turn + next turn).
 */
public class StunEffect extends StatusEffect {

    public StunEffect() {
        super("Stun", 2);
    }

    @Override
    public boolean preventsAction() {
        return true;
    }
}
