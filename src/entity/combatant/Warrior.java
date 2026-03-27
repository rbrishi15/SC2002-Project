package entity.combatant;

import entity.action.ShieldBash;

/**
 * Warrior class. High HP and defense, uses Shield Bash as special skill.
 * Stats: HP:260, ATK:40, DEF:20, SPD:30
 */
public class Warrior extends Player {

    public Warrior() {
        super("Warrior", 260, 40, 20, 30, new ShieldBash());
    }
}
