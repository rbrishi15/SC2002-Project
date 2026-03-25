package entity.combatant;

import strategy.EnemyActionStrategy;

/**
 * Abstract enemy class. Uses Strategy pattern for action selection.
 */
public abstract class Enemy extends Combatant {
    private EnemyActionStrategy actionStrategy;

    public Enemy(String name, int hp, int attack, int defense, int speed, EnemyActionStrategy actionStrategy) {
        super(name, hp, attack, defense, speed);
        this.actionStrategy = actionStrategy;
    }

    public EnemyActionStrategy getActionStrategy() {
        return actionStrategy;
    }
}
