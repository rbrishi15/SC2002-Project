package entity.combatant;

import entity.statuseffect.StatusEffect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Abstract base class for all combatants in the game (players and enemies).
 * LSP: BattleEngine works with Combatant references — any subtype is interchangeable.
 */
public abstract class Combatant {
    protected String name;
    protected int hp;
    protected int maxHp;
    protected int attack;
    protected int defense;
    protected int speed;
    protected List<StatusEffect> statusEffects;

    public Combatant(String name, int hp, int attack, int defense, int speed) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.statusEffects = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public int getEffectiveAttack() {
        int bonus = 0;
        for (StatusEffect e : statusEffects) {
            bonus += e.getAttackModifier();
        }
        return attack + bonus;
    }

    public int getEffectiveDefense() {
        int bonus = 0;
        for (StatusEffect e : statusEffects) {
            bonus += e.getDefenseModifier();
        }
        return defense + bonus;
    }

    public void takeDamage(int amount) {
        for (StatusEffect e : statusEffects) {
            amount = e.modifyIncomingDamage(amount);
        }
        hp = Math.max(0, hp - amount);
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public boolean canAct() {
        for (StatusEffect e : statusEffects) {
            if (e.preventsAction()) {
                return false;
            }
        }
        return true;
    }

    public void addStatusEffect(StatusEffect effect) {
        statusEffects.add(effect);
    }

    public void applyStatusEffects() {
        Iterator<StatusEffect> it = statusEffects.iterator();
        while (it.hasNext()) {
            StatusEffect e = it.next();
            e.tick();
            if (e.isExpired()) {
                e.onExpire(this);
                it.remove();
            }
        }
    }

    public void removeExpiredEffects() {
        Iterator<StatusEffect> it = statusEffects.iterator();
        while (it.hasNext()) {
            StatusEffect e = it.next();
            if (e.isExpired()) {
                e.onExpire(this);
                it.remove();
            }
        }
    }

    public List<StatusEffect> getStatusEffects() {
        return Collections.unmodifiableList(statusEffects);
    }

    public boolean isPlayerControlled() {
        return false;
    }

    @Override
    public String toString() {
        return name;
    }
}
