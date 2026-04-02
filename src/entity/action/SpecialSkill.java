package entity.action;

/**
 * Interface for special skills that extend Action with cooldown mechanics.
 * ISP: separates cooldown concern from basic Action interface.
 */
public interface SpecialSkill extends Action {
    int getCooldown();

    boolean requiresTarget();

    @Override
    default boolean triggersSkillCooldown() {
        return true;
    }
}
