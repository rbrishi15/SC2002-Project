package strategy;

import entity.combatant.Combatant;

import java.util.ArrayList;
import java.util.List;

/**
 * Turn order strategy that sorts combatants by speed in descending order.
 * Higher speed goes first.
 */
public class SpeedBasedOrder implements TurnOrderStrategy {

    @Override
    public List<Combatant> determineTurnOrder(List<Combatant> combatants) {
        List<Combatant> order = new ArrayList<>(combatants);
        order.sort((a, b) -> b.getSpeed() - a.getSpeed());
        return order;
    }
}
