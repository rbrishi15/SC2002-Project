package entity.action;

import entity.combatant.Combatant;
import control.BattleContext;

/**
 * Interface for all actions that can be performed during combat.
 * Follows the Command pattern - each action encapsulates a game action as an object.
 */
public interface Action {
    void execute(Combatant source, Combatant target, BattleContext context);

    String getName();

    default boolean triggersSkillCooldown() {
        return false;
    }
}
