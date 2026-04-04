package entity.action;

import entity.combatant.Combatant;
import entity.combatant.Player;
import entity.item.Item;
import control.BattleContext;

/**
 * Action that uses an item from the player's inventory.
 * Delegates to the Item's use method.
 */
public class UseItem implements Action {
    private Item item;

    public UseItem(Item item) {
        this.item = item;
    }

    @Override
    public void execute(Combatant source, Combatant target, BattleContext context) {
        item.use((Player) source, target, context);
    }

    @Override
    public String getName() {
        return "Use " + item.getName();
    }

    public Item getItem() {
        return item;
    }
}
