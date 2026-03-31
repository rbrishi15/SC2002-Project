package entity.statuseffect;

/**
 * Arcane Blast buff that increases attack by 10 per enemy killed.
 * Lasts until end of level (very high duration).
 */
public class ArcaneBlastBuff extends StatusEffect {
    private int attackBonus;

    public ArcaneBlastBuff(int attackBonus) {
        super("Arcane Power", 999);
        this.attackBonus = attackBonus;
    }

    @Override
    public int getAttackModifier() {
        return attackBonus;
    }
}
