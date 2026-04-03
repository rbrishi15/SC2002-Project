package entity.item;

import entity.combatant.Combatant;
import entity.combatant.Player;
import control.BattleContext;

/**
 * Power Stone item. Triggers the player's special skill effect
 * without starting or changing the cooldown timer.
 */
public class PowerStone implements Item {

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        user.getSpecialSkill().execute(user, target, context);
    }

    @Override
    public String getName() {
        return "Power Stone";
    }

    @Override
    public String getDescription() {
        return "Triggers your special skill without affecting cooldown";
    }

    @Override
    public boolean requiresTarget(Player user) {
        return user.getSpecialSkill().requiresTarget();
    }
}
