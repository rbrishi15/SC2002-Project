package entity.item;

import entity.combatant.Combatant;
import entity.combatant.Player;
import control.BattleContext;

/**
 * Interface for all usable items in the game.
 * Each item type is its own class implementing this interface (OCP).
 */
public interface Item {
    void use(Player user, Combatant target, BattleContext context);

    String getName();

    String getDescription();

    boolean requiresTarget(Player user);
}
