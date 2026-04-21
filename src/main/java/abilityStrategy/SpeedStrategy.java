package abilityStrategy;
import objects.Bird;

/**
 * Concrete implementation of {@link AbilityStrategy} that provides
 * a speed boost ability for a bird.
 *
 * When activated, the bird's velocity is increased 2 times, allowing it to
 * travel faster and potentially deal more impact damage.
 *
 * This ability modifies both horizontal and vertical velocity components,
 * effectively amplifying the bird's kinetic motion.
 */
public class SpeedStrategy implements AbilityStrategy{

    /**
     * Implements useAbility method. Executes the speed boost ability.
     *
     * This method:
     *  - Marks the ability as used
     *  - Doubles the bird's current velocity in both directions
     *
     * @param bird the bird using the ability
     */
    @Override
    public void useAbility(Bird bird) {
        bird.setAbilityUse();
        bird.setVelocityX(bird.getVelocityX() * 2);
        bird.setVelocityY(bird.getVelocityY() * 2);

    }
}
