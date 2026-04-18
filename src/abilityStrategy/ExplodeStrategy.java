package abilityStrategy;

import levels.Level;
import objects.Bird;
import objects.Obstacle;
import objects.Pig;
import java.util.ArrayList;
import java.util.List;

public class ExplodeStrategy implements AbilityStrategy {

    @Override
    public void useAbility(Bird bird) {
        bird.setAbilityUse();
        Level level = bird.getCurrentLevel();
        if (level == null) return;

        double explosionRadius = 200;
        double maxDamage = 300;

        double birdCenterX = bird.getX() + bird.getWidth() / 2;
        double birdCenterY = bird.getY() + bird.getHeight() / 2;

        level.addExplosion(birdCenterX, birdCenterY, explosionRadius);

        List<Pig> pigs = new ArrayList<>(level.getPigs());
        for (Pig pig : pigs) {
            double pigCenterX = pig.getX() + pig.getWidth() / 2;
            double pigCenterY = pig.getY() + pig.getHeight() / 2;

            double dx = birdCenterX - pigCenterX;
            double dy = birdCenterY - pigCenterY;
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < explosionRadius) {
                double damage = maxDamage * (1 - (distance / explosionRadius));
                pig.takeDamage(damage);
            }
        }

        List<Obstacle> obstacles = new ArrayList<>(level.getObstacles());
        for (Obstacle obstacle : obstacles) {
            double obsCenterX = obstacle.getX() + obstacle.getWidth() / 2;
            double obsCenterY = obstacle.getY() + obstacle.getHeight() / 2;

            double dx = birdCenterX - obsCenterX;
            double dy = birdCenterY - obsCenterY;
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < explosionRadius) {
                double damage = maxDamage * (1 - (distance / explosionRadius));
                obstacle.takeDamage(damage);
            }
        }


        bird.setVelocityX(bird.getVelocityX() * 0.3);
        bird.setVelocityY(bird.getVelocityY() * 0.3);
    }
}
