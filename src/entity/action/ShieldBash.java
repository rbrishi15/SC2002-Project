package entity.action;

import entity.combatant.Combatant;
import entity.statuseffect.StunEffect;
import control.BattleContext;

/**
 * Warrior's special skill. Deals BasicAttack damage and applies Stun to the target.
 * Stun lasts for current turn + next turn (duration 2).
 * Cooldown: 3 turns after use (including the turn it was used).
 */
public class ShieldBash implements SpecialSkill {

    @Override
    public void execute(Combatant source, Combatant target, BattleContext context) {
        int damage = Math.max(0, source.getEffectiveAttack() - target.getEffectiveDefense());
        target.takeDamage(damage);
        if (target.isAlive()) {
            target.addStatusEffect(new StunEffect());
        }
    }

    @Override
    public String getName() {
        return "Shield Bash";
    }

    @Override
    public int getCooldown() {
        return 3;
    }

    @Override
    public boolean requiresTarget() {
        return true;
    }
}
