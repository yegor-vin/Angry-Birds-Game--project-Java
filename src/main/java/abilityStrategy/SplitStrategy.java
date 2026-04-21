package abilityStrategy;

import abilityStrategy.AbilityStrategy;
import objects.Bird;
import objects.Blue;

/**
 * Concrete implementation of {@link AbilityStrategy} that provides
 * a splitting ability for a bird.
 *
 * When activated, the original bird creates two additional birds that
 * diverge vertically, allowing the player to hit multiple targets or
 * increase the area of impact.
 *
 * The spawned birds inherit the original bird's position and horizontal
 * velocity, but their vertical velocities are adjusted to create
 * separation.
 */
public class SplitStrategy implements AbilityStrategy {

    /**
     * Implements useAbility method. Executes the split ability.
     * This method:
     * - Marks the ability as used
     * - Creates two new birds at the current position
     * - Assigns them modified velocities (upward and downward)
     * - Adds them to the current level
     *
     * @param bird the bird triggering the split ability
     */
    @Override
    public void useAbility(Bird bird) {
        bird.setAbilityUse();


        Bird upperBird = new Blue(bird.getX(), bird.getY(), 60.0, 60.0, 1, this, bird.getCurrentLevel());
        upperBird.setAbilityUse();

        Bird lowerBird = new Blue(bird.getX(), bird.getY(), 60.0, 60.0, 1, this, bird.getCurrentLevel());
        lowerBird.setAbilityUse();

        upperBird.launch();
        lowerBird.launch();

        upperBird.setCanBeLaunched(false);
        lowerBird.setCanBeLaunched(false);

        upperBird.setVelocityX(bird.getVelocityX());
        upperBird.setVelocityY(bird.getVelocityY() - 80);

        lowerBird.setVelocityX(bird.getVelocityX());
        lowerBird.setVelocityY(bird.getVelocityY() + 80);

        bird.getCurrentLevel().addBird(upperBird);
        bird.getCurrentLevel().addBird(lowerBird);

    }
}
