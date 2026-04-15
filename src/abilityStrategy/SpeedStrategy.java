package abilityStrategy;
import objects.Bird;

public class SpeedStrategy implements AbilityStrategy{

    @Override
    public void useAbility(Bird bird) {
        bird.setVelocityX(bird.getVelocityX() * 1.9);
        bird.setVelocityY(bird.getVelocityY() * 1.9);

    }
}
