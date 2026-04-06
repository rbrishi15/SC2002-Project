package strategy;

import entity.action.BasicAttack;
import entity.combatant.Combatant;
import entity.combatant.Enemy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Basic enemy AI strategy: always performs a BasicAttack on a random alive player.
 */
public class BasicAttackStrategy implements EnemyActionStrategy {
    private Random random = new Random();

    @Override
    public ActionResult chooseAction(Enemy source, List<Combatant> targets) {
        List<Combatant> playerTargets = new ArrayList<>();
        for (Combatant c : targets) {
            if (c.isPlayerControlled() && c.isAlive()) {
                playerTargets.add(c);
            }
        }
        Combatant target = playerTargets.get(random.nextInt(playerTargets.size()));
        return new ActionResult(new BasicAttack(), target);
    }
}
