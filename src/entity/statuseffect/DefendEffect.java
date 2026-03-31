package entity.statuseffect;

/**
 * Defend effect that increases defense by 10.
 * Duration: 2 turns (current round + next round).
 */
public class DefendEffect extends StatusEffect {

    public DefendEffect() {
        super("Defend", 2);
    }

    @Override
    public int getDefenseModifier() {
        return 10;
    }
}
