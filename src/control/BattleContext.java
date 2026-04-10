package control;

import entity.combatant.Combatant;
import entity.combatant.Enemy;
import entity.combatant.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Holds the state of a battle: all combatants, round tracking, and convenience queries.
 */
public class BattleContext {
    private Player player;
    private List<Enemy> enemies;
    private int currentRound;

    public BattleContext(Player player, List<Enemy> enemies) {
        this.player = player;
        this.enemies = new ArrayList<>(enemies);
        this.currentRound = 0;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Combatant> getAllCombatants() {
        List<Combatant> all = new ArrayList<>();
        all.add(player);
        all.addAll(enemies);
        return all;
    }

    public List<Combatant> aliveCombatants() {
        List<Combatant> alive = new ArrayList<>();
        for (Combatant c : getAllCombatants()) {
            if (c.isAlive()) {
                alive.add(c);
            }
        }
        return alive;
    }

    public List<Enemy> aliveEnemies() {
        List<Enemy> alive = new ArrayList<>();
        for (Enemy e : enemies) {
            if (e.isAlive()) {
                alive.add(e);
            }
        }
        return alive;
    }

    public boolean isPlayerDefeated() {
        return !player.isAlive();
    }

    public boolean areAllEnemiesDefeated() {
        for (Enemy e : enemies) {
            if (e.isAlive()) {
                return false;
            }
        }
        return true;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void incrementRound() {
        currentRound++;
    }

    public void addEnemies(List<Enemy> newEnemies) {
        enemies.addAll(newEnemies);
    }
}
