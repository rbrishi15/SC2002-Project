package strategy;

import entity.action.Action;
import entity.combatant.Combatant;

/**
 * Encapsulates the result of an action selection: the action to perform and the target.
 */
public class ActionResult {
    private Action action;
    private Combatant target;

    public ActionResult(Action action, Combatant target) {
        this.action = action;
        this.target = target;
    }

    public Action getAction() {
        return action;
    }

    public Combatant getTarget() {
        return target;
    }
}
