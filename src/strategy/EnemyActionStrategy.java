package strategy;

import entity.combatant.Enemy;
import entity.combatant.Combatant;

import java.util.List;

/**
 * Strategy interface for enemy action selection.
 * OCP: new enemy AI strategies can be added without modifying existing code.
 */
public interface EnemyActionStrategy {
    ActionResult chooseAction(Enemy source, List<Combatant> targets);
}
