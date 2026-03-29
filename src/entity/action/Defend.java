package entity.action;

import entity.combatant.Combatant;
import entity.statuseffect.DefendEffect;
import control.BattleContext;

/**
 * Defend action. Adds +10 defense to the source for 2 turns (current + next round).
 */
public class Defend implements Action {

    @Override
    public void execute(Combatant source, Combatant target, BattleContext context) {
        source.addStatusEffect(new DefendEffect());
    }

    @Override
    public String getName() {
        return "Defend";
    }
}
