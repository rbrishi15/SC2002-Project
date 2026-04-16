package util;

import entity.combatant.Player;
import entity.combatant.Warrior;
import entity.combatant.Wizard;
import entity.item.Item;
import entity.item.Potion;
import entity.item.PowerStone;
import entity.item.SmokeBomb;

/**
 * Factory for creating player characters and items with preset configurations.
 */
public class CombatantFactory {

    public static Player createPlayer(int choice) {
        switch (choice) {
            case 1:
                return new Warrior();
            case 2:
                return new Wizard();
            default:
                return new Warrior();
        }
    }

    public static Item createItem(int choice) {
        switch (choice) {
            case 1:
                return new Potion();
            case 2:
                return new PowerStone();
            case 3:
                return new SmokeBomb();
            default:
                return new Potion();
        }
    }
}
