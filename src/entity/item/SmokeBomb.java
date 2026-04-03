package entity.item;

import entity.combatant.Combatant;
import entity.combatant.Player;
import entity.statuseffect.SmokeBombEffect;
import control.BattleContext;

/**
 * Smoke Bomb item. Applies Smoke Screen effect to the player for 2 turns.
 * Enemy attacks deal 0 damage while active.
 */
public class SmokeBomb implements Item {

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        user.addStatusEffect(new SmokeBombEffect());
    }

    @Override
    public String getName() {
        return "Smoke Bomb";
    }

    @Override
    public String getDescription() {
        return "Blocks all incoming damage for 2 turns";
    }

    @Override
    public boolean requiresTarget(Player user) {
        return false;
    }
}
