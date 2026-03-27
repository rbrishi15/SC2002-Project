package entity.combatant;

import entity.action.ArcaneBlast;

/**
 * Wizard class. High attack power, uses Arcane Blast as special skill.
 * Stats: HP:200, ATK:50, DEF:10, SPD:20
 */
public class Wizard extends Player {

    public Wizard() {
        super("Wizard", 200, 50, 10, 20, new ArcaneBlast());
    }
}
