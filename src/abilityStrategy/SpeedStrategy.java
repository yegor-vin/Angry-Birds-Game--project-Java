package abilityStrategy;
import objects.Bird;

public class SpeedStrategy implements AbilityStrategy{

    @Override
    public void useAbility(Bird bird) {
        bird.setAbilityUse();
        bird.setVelocityX(bird.getVelocityX() * 2);
        bird.setVelocityY(bird.getVelocityY() * 2);

    }
}
