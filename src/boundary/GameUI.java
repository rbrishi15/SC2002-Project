package boundary;

import control.BattleContext;
import control.BattleResult;
import entity.combatant.Combatant;
import entity.combatant.Enemy;
import entity.combatant.Player;
import entity.item.Item;
import entity.level.Level;
import entity.statuseffect.StatusEffect;

import java.util.List;
import java.util.Scanner;

/**
 * Boundary class — handles ALL System.out and System.in operations.
 * SRP: only responsible for display and input. No game logic.
 * BCE: this is the only class that touches I/O.
 */
public class GameUI {
    private Scanner scanner;

    // ANSI colour codes
    private static final String RESET = "\033[0m";
    private static final String BOLD = "\033[1m";
    private static final String RED = "\033[31m";
    private static final String GREEN = "\033[32m";
    private static final String YELLOW = "\033[33m";
    private static final String BLUE = "\033[34m";
    private static final String PURPLE = "\033[35m";
    private static final String CYAN = "\033[36m";
    private static final String WHITE = "\033[37m";

    public GameUI() {
        this.scanner = new Scanner(System.in);
    }

    // ==================== SETUP SCREENS ====================

    public void showWelcome() {
        clearScreen();
        System.out.println(BOLD + CYAN + "========================================" + RESET);
        System.out.println(BOLD + CYAN + "     TURN-BASED COMBAT ARENA" + RESET);
        System.out.println(BOLD + CYAN + "========================================" + RESET);
        System.out.println();
    }

    public int getClassChoice() {
        System.out.println(BOLD + "Choose your class:" + RESET);
        System.out.println();
        System.out.println(YELLOW + "  [1] Warrior" + RESET);
        System.out.println("      HP: 260  ATK: 40  DEF: 20  SPD: 30");
        System.out.println("      Special: Shield Bash (damage + stun)");
        System.out.println();
        System.out.println(PURPLE + "  [2] Wizard" + RESET);
        System.out.println("      HP: 200  ATK: 50  DEF: 10  SPD: 20");
        System.out.println("      Special: Arcane Blast (AoE + ATK buff on kill)");
        System.out.println();
        System.out.print(BOLD + "Enter choice (1-2): " + RESET);
        return getValidInput(1, 2);
    }

    public int getItemChoice(int itemNumber) {
        System.out.println();
        System.out.println(BOLD + "Choose item " + itemNumber + " of 2 (duplicates allowed):" + RESET);
        System.out.println();
        System.out.println("  [1] " + GREEN + "Potion" + RESET + "       — Heals 100 HP (capped at max HP)");
        System.out.println("  [2] " + PURPLE + "Power Stone" + RESET + "  — Triggers your special skill (no cooldown cost)");
        System.out.println("  [3] " + YELLOW + "Smoke Bomb" + RESET + "   — Blocks all incoming damage for 2 turns");
        System.out.println();
        System.out.print(BOLD + "Enter choice (1-3): " + RESET);
        return getValidInput(1, 3);
    }

    public int getDifficultyChoice() {
        System.out.println();
        System.out.println(BOLD + "Choose difficulty:" + RESET);
        System.out.println();
        System.out.println("  [1] " + GREEN + "Easy" + RESET + "    — 3 Goblins");
        System.out.println("  [2] " + YELLOW + "Medium" + RESET + "  — 1 Goblin + 1 Wolf, backup: 2 Wolves");
        System.out.println("  [3] " + RED + "Hard" + RESET + "    — 2 Goblins, backup: 1 Goblin + 2 Wolves");
        System.out.println();
        System.out.println(BOLD + "Enemy Types:" + RESET);
        System.out.println("  Goblin — HP: 55  ATK: 35  DEF: 15  SPD: 25");
        System.out.println("  Wolf   — HP: 40  ATK: 45  DEF: 5   SPD: 35");
        System.out.println();
        System.out.print(BOLD + "Enter choice (1-3): " + RESET);
        return getValidInput(1, 3);
    }

    public void showBattleStart(Player player, Level level) {
        System.out.println();
        System.out.println(BOLD + CYAN + "========================================" + RESET);
        System.out.println(BOLD + "  " + player.getName() + " enters the " + level.getDifficultyName() + " arena!" + RESET);
        System.out.println(BOLD + CYAN + "========================================" + RESET);
        System.out.println();
        System.out.println("  " + player.getName() + " — " + getHpBar(player));
        System.out.println("  ATK: " + player.getAttack() + "  DEF: " + player.getDefense() + "  SPD: " + player.getSpeed());
        System.out.print("  Items: ");
        List<Item> items = player.getItems();
        for (int i = 0; i < items.size(); i++) {
            System.out.print(items.get(i).getName());
            if (i < items.size() - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.println("  Special: " + player.getSpecialSkill().getName() + " (Cooldown: " + player.getSpecialSkill().getCooldown() + " turns)");
        System.out.println();
        pressEnterToContinue();
    }

    // ==================== BATTLE DISPLAY ====================

    public void showRoundStart(int round) {
        System.out.println();
        System.out.println(BOLD + CYAN + "============ ROUND " + round + " ============" + RESET);
    }

    public void showTurnOrder(List<Combatant> turnOrder) {
        System.out.print(BOLD + "Turn Order: " + RESET);
        for (int i = 0; i < turnOrder.size(); i++) {
            Combatant c = turnOrder.get(i);
            String colour = c.isPlayerControlled() ? GREEN : RED;
            System.out.print(colour + c.getName() + RESET + " (SPD:" + c.getSpeed() + ")");
            if (i < turnOrder.size() - 1) System.out.print(" → ");
        }
        System.out.println();
        System.out.println();
    }

    public void showTurnStart(Combatant combatant) {
        String colour = combatant.isPlayerControlled() ? GREEN : RED;
        System.out.println(BOLD + "--- " + colour + combatant.getName() + "'s Turn" + RESET + BOLD + " ---" + RESET);
        System.out.println("  " + getHpBar(combatant));
    }

    public void showActiveEffects(Combatant combatant) {
        List<StatusEffect> effects = combatant.getStatusEffects();
        if (!effects.isEmpty()) {
            System.out.print("  " + YELLOW + "Active Effects: " + RESET);
            for (int i = 0; i < effects.size(); i++) {
                System.out.print(YELLOW + effects.get(i).toString() + RESET);
                if (i < effects.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }

    public void showCannotAct(Combatant combatant) {
        System.out.println("  " + YELLOW + combatant.getName() + " is stunned and cannot act!" + RESET);
        System.out.println();
    }

    public int getPlayerActionChoice(List<String> actions, Player player) {
        System.out.println();
        System.out.println(BOLD + "  Choose action:" + RESET);
        for (int i = 0; i < actions.size(); i++) {
            String actionName = actions.get(i);
            String colour = WHITE;
            if (actionName.equals("Basic Attack")) colour = WHITE;
            else if (actionName.equals("Defend")) colour = BLUE;
            else if (actionName.equals("Use Item")) colour = GREEN;
            else colour = PURPLE;
            System.out.println("    [" + (i + 1) + "] " + colour + actionName + RESET);
        }
        if (!player.isSpecialReady() && player.getCooldownRemaining() > 0) {
            System.out.println("    " + YELLOW + "(" + player.getSpecialSkill().getName()
                    + " on cooldown: " + player.getCooldownRemaining() + " turns)" + RESET);
        }
        System.out.print(BOLD + "  Enter choice: " + RESET);
        return getValidInput(1, actions.size());
    }

    public Combatant selectTarget(List<Enemy> enemies) {
        System.out.println();
        System.out.println(BOLD + "  Select target:" + RESET);
        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            System.out.println("    [" + (i + 1) + "] " + RED + e.getName() + RESET + " — " + getHpBar(e));
        }
        System.out.print(BOLD + "  Enter choice: " + RESET);
        int choice = getValidInput(1, enemies.size());
        return enemies.get(choice - 1);
    }

    public Item selectItem(List<Item> items) {
        System.out.println();
        System.out.println(BOLD + "  Select item to use:" + RESET);
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.println("    [" + (i + 1) + "] " + GREEN + item.getName() + RESET + " — " + item.getDescription());
        }
        System.out.print(BOLD + "  Enter choice: " + RESET);
        int choice = getValidInput(1, items.size());
        return items.get(choice - 1);
    }

    public void showActionExecution(Combatant source, String actionName, Combatant target) {
        String sourceColour = source.isPlayerControlled() ? GREEN : RED;
        String targetColour = target.isPlayerControlled() ? GREEN : RED;

        if (source == target) {
            System.out.println("  " + sourceColour + source.getName() + RESET
                    + " uses " + BOLD + actionName + RESET + "!");
        } else {
            System.out.println("  " + sourceColour + source.getName() + RESET
                    + " uses " + BOLD + actionName + RESET
                    + " on " + targetColour + target.getName() + RESET + "!");
        }
    }

    public void showDamage(Combatant target, int damage, int currentHp) {
        String colour = target.isPlayerControlled() ? GREEN : RED;
        if (damage == 0) {
            System.out.println("  " + YELLOW + "No damage dealt to " + target.getName() + "!" + RESET);
        } else {
            System.out.println("  " + RED + "→ " + damage + " damage" + RESET
                    + " to " + colour + target.getName() + RESET
                    + " | " + getHpBar(target));
        }
    }

    public void showHealing(Combatant target, int amount, int currentHp, int maxHp) {
        System.out.println("  " + GREEN + "→ +" + amount + " HP healed" + RESET
                + " | " + getHpBar(target));
    }

    public void showElimination(Combatant combatant) {
        String colour = combatant.isPlayerControlled() ? GREEN : RED;
        System.out.println("  " + BOLD + RED + "✘ " + colour + combatant.getName()
                + " has been eliminated!" + RESET);
    }

    public void showAttackBuff(Combatant combatant, int amount) {
        System.out.println("  " + PURPLE + "★ " + combatant.getName() + " gained +" + amount
                + " ATK! (Total ATK: " + combatant.getEffectiveAttack() + ")" + RESET);
    }

    public void showBackupSpawn(List<Enemy> enemies) {
        System.out.println();
        System.out.println(BOLD + RED + "========================================" + RESET);
        System.out.println(BOLD + RED + "  BACKUP ENEMIES HAVE ARRIVED!" + RESET);
        System.out.println(BOLD + RED + "========================================" + RESET);
        for (Enemy e : enemies) {
            System.out.println("  " + RED + e.getName() + RESET + " — HP: " + e.getHp()
                    + "  ATK: " + e.getAttack() + "  DEF: " + e.getDefense() + "  SPD: " + e.getSpeed());
        }
        System.out.println();
    }

    public void showRoundSummary(BattleContext context) {
        System.out.println();
        System.out.println(BOLD + "--- End of Round " + context.getCurrentRound() + " ---" + RESET);
        Player player = context.getPlayer();
        String pColour = player.isAlive() ? GREEN : RED;
        System.out.println("  " + pColour + player.getName() + RESET + " — " + getHpBar(player)
                + (player.getStatusEffects().isEmpty() ? "" : " " + YELLOW + effectsString(player) + RESET));

        for (Enemy e : context.getEnemies()) {
            String eColour = e.isAlive() ? RED : YELLOW;
            if (e.isAlive()) {
                System.out.println("  " + eColour + e.getName() + RESET + " — " + getHpBar(e)
                        + (e.getStatusEffects().isEmpty() ? "" : " " + YELLOW + effectsString(e) + RESET));
            } else {
                System.out.println("  " + YELLOW + e.getName() + " — ELIMINATED" + RESET);
            }
        }
        System.out.println();
    }

    // ==================== GAME END SCREENS ====================

    public void showVictory(BattleResult result) {
        System.out.println();
        System.out.println(BOLD + GREEN + "========================================" + RESET);
        System.out.println(BOLD + GREEN + "            VICTORY!" + RESET);
        System.out.println(BOLD + GREEN + "========================================" + RESET);
        System.out.println();
        System.out.println(GREEN + "  Congratulations, you have defeated all your enemies." + RESET);
        System.out.println();
        System.out.println("  Remaining HP: " + result.getRemainingHp() + "/" + result.getMaxHp());
        System.out.println("  Total Rounds: " + result.getTotalRounds());
        System.out.println("  Total Damage Dealt: " + result.getTotalDamageDealt());
        System.out.println("  Total Damage Taken: " + result.getTotalDamageTaken());
        System.out.println("  Items Used: " + result.getItemsUsed());
        System.out.println();
    }

    public void showDefeat(BattleResult result) {
        System.out.println();
        System.out.println(BOLD + RED + "========================================" + RESET);
        System.out.println(BOLD + RED + "            DEFEAT" + RESET);
        System.out.println(BOLD + RED + "========================================" + RESET);
        System.out.println();
        System.out.println(RED + "  Defeated. Don't give up, try again!" + RESET);
        System.out.println();
        System.out.println("  Enemies Remaining: " + result.getEnemiesRemaining());
        System.out.println("  Total Rounds Survived: " + result.getTotalRounds());
        System.out.println("  Total Damage Dealt: " + result.getTotalDamageDealt());
        System.out.println("  Total Damage Taken: " + result.getTotalDamageTaken());
        System.out.println("  Items Used: " + result.getItemsUsed());
        System.out.println();
    }

    public int getEndGameChoice() {
        System.out.println(BOLD + "What would you like to do?" + RESET);
        System.out.println("  [1] Replay with same settings");
        System.out.println("  [2] New game (back to home)");
        System.out.println("  [3] Exit");
        System.out.println();
        System.out.print(BOLD + "Enter choice (1-3): " + RESET);
        return getValidInput(1, 3);
    }

    public void showGoodbye() {
        System.out.println();
        System.out.println(BOLD + CYAN + "Thanks for playing! Goodbye." + RESET);
        System.out.println();
    }

    // ==================== UTILITY METHODS ====================

    private int getValidInput(int min, int max) {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                int input = Integer.parseInt(line);
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.print(RED + "  Please enter a number between " + min + " and " + max + ": " + RESET);
            } catch (NumberFormatException e) {
                System.out.print(RED + "  Invalid input. Please enter a number: " + RESET);
            }
        }
    }

    private String getHpBar(Combatant combatant) {
        int hp = combatant.getHp();
        int maxHp = combatant.getMaxHp();
        int barLength = 20;
        int filled = (maxHp > 0) ? (int) Math.round((double) hp / maxHp * barLength) : 0;
        int empty = barLength - filled;

        String barColour;
        double hpPercent = (double) hp / maxHp;
        if (hpPercent > 0.6) barColour = GREEN;
        else if (hpPercent > 0.3) barColour = YELLOW;
        else barColour = RED;

        StringBuilder bar = new StringBuilder();
        bar.append(barColour).append("[");
        for (int i = 0; i < filled; i++) bar.append("█");
        for (int i = 0; i < empty; i++) bar.append("░");
        bar.append("] ").append(hp).append("/").append(maxHp).append(" HP").append(RESET);
        return bar.toString();
    }

    private String effectsString(Combatant combatant) {
        List<StatusEffect> effects = combatant.getStatusEffects();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < effects.size(); i++) {
            sb.append(effects.get(i).getName());
            if (i < effects.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void pressEnterToContinue() {
        System.out.print(BOLD + "Press Enter to continue..." + RESET);
        scanner.nextLine();
    }
}
