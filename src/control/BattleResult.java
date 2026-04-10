package control;

/**
 * Holds the result of a battle: victory/defeat status and statistics.
 */
public class BattleResult {
    private boolean victory;
    private int totalRounds;
    private int remainingHp;
    private int maxHp;
    private int enemiesRemaining;
    private int totalDamageDealt;
    private int totalDamageTaken;
    private int itemsUsed;

    public BattleResult(boolean victory, BattleContext context) {
        this.victory = victory;
        this.totalRounds = context.getCurrentRound();
        this.remainingHp = context.getPlayer().getHp();
        this.maxHp = context.getPlayer().getMaxHp();
        this.enemiesRemaining = context.aliveEnemies().size();
    }

    public boolean isVictory() {
        return victory;
    }

    public int getTotalRounds() {
        return totalRounds;
    }

    public int getRemainingHp() {
        return remainingHp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getEnemiesRemaining() {
        return enemiesRemaining;
    }

    public int getTotalDamageDealt() {
        return totalDamageDealt;
    }

    public void addDamageDealt(int damage) {
        this.totalDamageDealt += damage;
    }

    public int getTotalDamageTaken() {
        return totalDamageTaken;
    }

    public void addDamageTaken(int damage) {
        this.totalDamageTaken += damage;
    }

    public int getItemsUsed() {
        return itemsUsed;
    }

    public void incrementItemsUsed() {
        this.itemsUsed++;
    }
}
