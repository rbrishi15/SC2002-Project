package entity.item;

import entity.combatant.Combatant;
import entity.combatant.Player;
import control.BattleContext;

/**
 * Potion item. Heals 100 HP, capped at maxHP.
 */
public class Potion implements Item {

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        user.heal(100);
    }

    @Override
    public String getName() {
        return "Potion";
    }

    @Override
    public String getDescription() {
        return "Heals 100 HP (capped at max HP)";
    }

    @Override
    public boolean requiresTarget(Player user) {
        return false;
    }
}
