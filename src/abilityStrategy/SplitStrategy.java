package abilityStrategy;

import abilityStrategy.AbilityStrategy;
import objects.Bird;
import objects.Blue;

public class SplitStrategy implements AbilityStrategy {

    @Override
    public void useAbility(Bird bird) {
        bird.setAbilityUse();


        Bird upperBird = new Blue(bird.getX(), bird.getY(), 60.0, 60.0, 1, this, bird.getCurrentLevel());
        upperBird.setAbilityUse();

        Bird lowerBird = new Blue(bird.getX(), bird.getY(), 60.0, 60.0, 1, this,  bird.getCurrentLevel());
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
