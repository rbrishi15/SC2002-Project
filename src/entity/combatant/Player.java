package entity.combatant;

import entity.action.SpecialSkill;
import entity.item.Item;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract player class. Extends Combatant with items, special skill, and cooldown mechanics.
 */
public abstract class Player extends Combatant {
    private List<Item> items;
    private SpecialSkill specialSkill;
    private int cooldownRemaining;

    public Player(String name, int hp, int attack, int defense, int speed, SpecialSkill specialSkill) {
        super(name, hp, attack, defense, speed);
        this.specialSkill = specialSkill;
        this.items = new ArrayList<>();
        this.cooldownRemaining = 0;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = new ArrayList<>(items);
    }

    public boolean hasItems() {
        return !items.isEmpty();
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public SpecialSkill getSpecialSkill() {
        return specialSkill;
    }

    public boolean isSpecialReady() {
        return cooldownRemaining == 0;
    }

    public int getCooldownRemaining() {
        return cooldownRemaining;
    }

    public void startCooldown() {
        cooldownRemaining = specialSkill.getCooldown();
    }

    public void reduceCooldown() {
        if (cooldownRemaining > 0) {
            cooldownRemaining--;
        }
    }

    @Override
    public boolean isPlayerControlled() {
        return true;
    }
}
