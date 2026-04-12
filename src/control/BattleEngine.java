package control;

import boundary.GameUI;
import entity.action.*;
import entity.combatant.*;
import entity.item.Item;
import entity.level.Level;
import strategy.ActionResult;
import strategy.TurnOrderStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controls the battle flow: rounds, turn order, action execution, win/lose checks.
 * DIP: depends on TurnOrderStrategy interface, not concrete implementation.
 * SRP: only manages battle mechanics — never prints directly.
 */
public class BattleEngine {
    private BattleContext context;
    private TurnOrderStrategy turnOrderStrategy;
    private GameUI ui;
    private Level level;
    private boolean backupSpawned;
    private BattleResult result;

    public BattleEngine(BattleContext context, TurnOrderStrategy turnOrderStrategy, GameUI ui, Level level) {
        this.context = context;
        this.turnOrderStrategy = turnOrderStrategy;
        this.ui = ui;
        this.level = level;
        this.backupSpawned = false;
    }

    public BattleResult runBattle() {
        result = new BattleResult(false, context);

        while (true) {
            context.incrementRound();
            ui.showRoundStart(context.getCurrentRound());

            List<Combatant> turnOrder = turnOrderStrategy.determineTurnOrder(context.aliveCombatants());
            ui.showTurnOrder(turnOrder);

            for (Combatant combatant : turnOrder) {
                if (!combatant.isAlive()) {
                    continue;
                }

                ui.showTurnStart(combatant);

                // Display active status effects
                if (!combatant.getStatusEffects().isEmpty()) {
                    ui.showActiveEffects(combatant);
                }

                // Check if combatant can act BEFORE ticking effects
                boolean canAct = combatant.canAct();

                // Tick and remove expired effects
                combatant.applyStatusEffects();

                if (!canAct) {
                    ui.showCannotAct(combatant);
                    // Stunned combatants do NOT get cooldown reduction
                    continue;
                }

                // Execute the turn
                if (combatant.isPlayerControlled()) {
                    handlePlayerTurn(context.getPlayer());
                } else {
                    handleEnemyTurn(combatant);
                }

                // Check win/lose conditions after each action
                if (context.isPlayerDefeated()) {
                    result = new BattleResult(false, context);
                    ui.showRoundSummary(context);
                    return result;
                }

                if (context.areAllEnemiesDefeated()) {
                    if (level.hasBackupSpawn() && !backupSpawned) {
                        backupSpawned = true;
                        List<Enemy> backup = level.getBackupSpawn();
                        context.addEnemies(backup);
                        ui.showBackupSpawn(backup);
                        break; // Break turn loop, start new round with recalculated turn order
                    }
                    result = new BattleResult(true, context);
                    ui.showRoundSummary(context);
                    return result;
                }
            }

            // End of round summary
            ui.showRoundSummary(context);
        }
    }

    private void handlePlayerTurn(Player player) {
        // Build available actions
        List<String> actionNames = new ArrayList<>();
        actionNames.add("Basic Attack");
        actionNames.add("Defend");
        if (player.hasItems()) {
            actionNames.add("Use Item");
        }
        if (player.isSpecialReady()) {
            actionNames.add(player.getSpecialSkill().getName());
        }

        int choice = ui.getPlayerActionChoice(actionNames, player);

        Action action;
        Combatant target = player;
        String chosenAction = actionNames.get(choice - 1);

        if (chosenAction.equals("Basic Attack")) {
            target = ui.selectTarget(context.aliveEnemies());
            action = new BasicAttack();
            ui.showActionExecution(player, action.getName(), target);
        } else if (chosenAction.equals("Defend")) {
            action = new Defend();
            target = player;
            ui.showActionExecution(player, action.getName(), player);
        } else if (chosenAction.equals("Use Item")) {
            Item item = ui.selectItem(player.getItems());
            if (item.requiresTarget(player)) {
                target = ui.selectTarget(context.aliveEnemies());
            }
            action = new UseItem(item);
            player.removeItem(item);
            result.incrementItemsUsed();
            ui.showActionExecution(player, "Use " + item.getName(), target);
        } else {
            // Special skill
            SpecialSkill skill = player.getSpecialSkill();
            if (skill.requiresTarget()) {
                target = ui.selectTarget(context.aliveEnemies());
            }
            action = skill;
            ui.showActionExecution(player, action.getName(), target);
        }

        // Snapshot HP before action
        Map<Combatant, Integer> hpBefore = snapshotHp();
        int atkBefore = player.getEffectiveAttack();

        // Execute action
        action.execute(player, target, context);

        // Show results
        showActionResults(hpBefore, atkBefore, player);

        // Set cooldown if special skill was used directly (not via PowerStone)
        if (action.triggersSkillCooldown()) {
            player.startCooldown();
        }

        // Reduce cooldown at end of player's turn
        player.reduceCooldown();
    }

    private void handleEnemyTurn(Combatant combatant) {
        // Find the Enemy object matching this combatant (avoids instanceof/casting)
        Enemy enemy = findEnemy(combatant);
        if (enemy == null) {
            return;
        }

        ActionResult actionResult = enemy.getActionStrategy().chooseAction(enemy, context.aliveCombatants());
        Action action = actionResult.getAction();
        Combatant target = actionResult.getTarget();

        ui.showActionExecution(combatant, action.getName(), target);

        // Snapshot HP before action
        Map<Combatant, Integer> hpBefore = snapshotHp();

        // Execute action
        action.execute(combatant, target, context);

        // Show results
        showActionResults(hpBefore, 0, null);
    }

    private Enemy findEnemy(Combatant combatant) {
        for (Enemy e : context.getEnemies()) {
            if (e == combatant) {
                return e;
            }
        }
        return null;
    }

    private Map<Combatant, Integer> snapshotHp() {
        Map<Combatant, Integer> snapshot = new HashMap<>();
        for (Combatant c : context.getAllCombatants()) {
            snapshot.put(c, c.getHp());
        }
        return snapshot;
    }

    private void showActionResults(Map<Combatant, Integer> hpBefore, int atkBefore, Player sourcePlayer) {
        for (Combatant c : context.getAllCombatants()) {
            int before = hpBefore.getOrDefault(c, 0);
            int after = c.getHp();

            if (after < before) {
                int damage = before - after;
                ui.showDamage(c, damage, after);
                if (c.isPlayerControlled()) {
                    result.addDamageTaken(damage);
                } else {
                    result.addDamageDealt(damage);
                }
            } else if (after > before) {
                int healed = after - before;
                ui.showHealing(c, healed, after, c.getMaxHp());
            }

            if (before > 0 && after <= 0) {
                ui.showElimination(c);
            }
        }

        // Show ATK buff if source gained attack (Arcane Blast kills)
        if (sourcePlayer != null) {
            int atkAfter = sourcePlayer.getEffectiveAttack();
            if (atkAfter > atkBefore) {
                ui.showAttackBuff(sourcePlayer, atkAfter - atkBefore);
            }
        }
    }
}
