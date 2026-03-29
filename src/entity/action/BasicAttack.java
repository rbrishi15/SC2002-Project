package entity.action;

import entity.combatant.Combatant;
import control.BattleContext;

/**
 * Basic attack action. Deals damage based on attacker's effective attack minus target's effective defense.
 */
public class BasicAttack implements Action {

    @Override
    public void execute(Combatant source, Combatant target, BattleContext context) {
        int damage = Math.max(0, source.getEffectiveAttack() - target.getEffectiveDefense());
        target.takeDamage(damage);
    }

    @Override
    public String getName() {
        return "Basic Attack";
    }
}
