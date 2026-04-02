package entity.action;

import entity.combatant.Combatant;
import entity.combatant.Enemy;
import entity.statuseffect.ArcaneBlastBuff;
import control.BattleContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Wizard's special skill. Deals BasicAttack damage to ALL alive enemies.
 * For each enemy killed, the Wizard gains +10 ATK (lasts until end of level).
 * The ATK buff stacks within the same blast: killing enemy A boosts ATK for enemy B's damage calculation.
 * Cooldown: 3 turns after use (including the turn it was used).
 */
public class ArcaneBlast implements SpecialSkill {

    @Override
    public void execute(Combatant source, Combatant target, BattleContext context) {
        List<Enemy> enemies = new ArrayList<>(context.aliveEnemies());
        for (Enemy enemy : enemies) {
            int damage = Math.max(0, source.getEffectiveAttack() - enemy.getEffectiveDefense());
            enemy.takeDamage(damage);
            if (!enemy.isAlive()) {
                source.addStatusEffect(new ArcaneBlastBuff(10));
            }
        }
    }

    @Override
    public String getName() {
        return "Arcane Blast";
    }

    @Override
    public int getCooldown() {
        return 3;
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }
}
