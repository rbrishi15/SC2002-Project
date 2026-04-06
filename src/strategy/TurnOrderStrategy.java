package strategy;

import entity.combatant.Combatant;

import java.util.List;

/**
 * Strategy interface for determining turn order in combat.
 * DIP: BattleEngine depends on this interface, not concrete implementations.
 */
public interface TurnOrderStrategy {
    List<Combatant> determineTurnOrder(List<Combatant> combatants);
}
