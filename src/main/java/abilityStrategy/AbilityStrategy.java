package abilityStrategy;

import objects.Bird;

/**
 * Defines a strategy for bird special abilities.
 *
 * This interface is part of the Strategy design pattern and allows
 * different bird types to execute unique behaviors without modifying
 * the core {@link Bird} class.
 *
 * Implementations of this interface encapsulate specific ability logic
 * (e.g., splitting into multiple birds, accelerating, exploding).
 */
public interface AbilityStrategy {
    /**
     * Executes the special ability of a bird.
     *
     * @param bird the bird using the ability
     */
    void useAbility(Bird bird);
}
