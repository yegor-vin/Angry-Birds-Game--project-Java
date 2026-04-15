package gameEngine;

import levels.Level;
import objects.Bird;
import objects.GameObject;
import objects.Pig;
import objects.Obstacle;
import java.util.List;
import java.util.ArrayList;

public class PhysicsEngine {

    private double gravity = 400;
    private double deltaTime = 0.016; // Approximately 60 FPS

    public void applyGravity(Bird bird) {
        bird.setVelocityY(bird.getVelocityY() + gravity * deltaTime);

        // Apply horizontal and vertical movement
        bird.setX(bird.getX() + bird.getVelocityX() * deltaTime);
        bird.setY(bird.getY() + bird.getVelocityY() * deltaTime);
    }

    public void update(Bird bird, Level level) {
        if (bird != null && bird.getIsLaunched()) {
            applyGravity(bird);

            if (bird.getY() + bird.getHeight() >= level.getGroundLevel()) {
                bird.setAbilityUse();
                bird.setY(level.getGroundLevel() - bird.getHeight());
                bird.setVelocityY(bird.getVelocityY() * -0.3); // Bounce
                bird.setVelocityX(bird.getVelocityX() * 0.95); // Friction

                if (Math.abs(bird.getVelocityX()) < 5) bird.setVelocityX(0);
                if (Math.abs(bird.getVelocityY()) < 5) bird.setVelocityY(0);
            }

            if (level.getPigs() != null) {
                for (Pig pig : level.getPigs()) {
                    if (checkCollision(bird, pig)) {
                        resolveCollision(pig, bird);
                    }
                }
            }
            
            for (Obstacle o : level.getObstacles()) {
                if (!o.isDead() && checkCollision(bird, o)) {
                    resolveCollision(o, bird);
                }
            }
        }

        handleChainReaction(level);
    }

    private void handleChainReaction(Level level) {
        List<GameObject> dynamicObjects = new ArrayList<>();
        dynamicObjects.addAll(level.getPigs());
        dynamicObjects.addAll(level.getObstacles());

        for (GameObject obj : dynamicObjects) {
            if (obj instanceof Obstacle && ((Obstacle) obj).isDead()) continue;
            if (obj instanceof Pig && ((Pig) obj).isDead()) continue;

            boolean hasSupport = false;


            if (obj.getY() + obj.getHeight() >= level.getGroundLevel() - 1) {
                hasSupport = true;
            } else {

                for (GameObject other : dynamicObjects) {
                    if (obj == other) continue;
                    if (other instanceof Obstacle && ((Obstacle) other).isDead()) continue;
                    if (other instanceof Pig && ((Pig) other).isDead()) continue;

                    if (Math.abs(obj.getX() - other.getX()) < Math.max(obj.getWidth(), other.getWidth()) &&
                        Math.abs((obj.getY() + obj.getHeight()) - other.getY()) < 2) {
                        hasSupport = true;
                        break;
                    }
                }
            }


            if (!hasSupport) {
                obj.setY(obj.getY() + 80 * deltaTime);
            }
        }
    }

    public boolean checkCollision(Bird bird, GameObject object) {
        return bird.intersects(object);
    }

    public void resolveCollision(GameObject obj, Bird bird) {
        double birdCenterX = bird.getX() + bird.getWidth() / 2;
        double birdCenterY = bird.getY() + bird.getHeight() / 2;
        double objCenterX = obj.getX() + obj.getWidth() / 2;
        double objCenterY = obj.getY() + obj.getHeight() / 2;

        double dx = birdCenterX - objCenterX;
        double dy = birdCenterY - objCenterY;
        
        double combinedHalfWidth = (bird.getWidth() + obj.getWidth()) / 2;
        double combinedHalfHeight = (bird.getHeight() + obj.getHeight()) / 2;

        double overlapX = combinedHalfWidth - Math.abs(dx);
        double overlapY = combinedHalfHeight - Math.abs(dy);


        double speed = Math.sqrt(bird.getVelocityX() * bird.getVelocityX() + bird.getVelocityY() * bird.getVelocityY());
        double damage = 0.1 * bird.getMass() * speed;

        if (obj instanceof Pig) {
            ((Pig) obj).takeDamage(damage);
        } else if (obj instanceof Obstacle) {
            ((Obstacle) obj).takeDamage(damage);
        }

        if (overlapY < overlapX && dy < 0) {
            bird.setVelocityY(Math.abs(bird.getVelocityY()) * -0.6);
            bird.setVelocityX(bird.getVelocityX() * 1.2);
            bird.setY(obj.getY() - bird.getHeight() - 5);
            return;
        }

        double birdMass =  bird.getMass();
        double objMass = obj.getMass();
        
        double slowdown = birdMass / (birdMass + (objMass * 0.5));
        slowdown = Math.max(0.2, Math.min(0.95, slowdown));
        
        bird.setVelocityX(bird.getVelocityX() * slowdown);
        bird.setVelocityY(bird.getVelocityY() * slowdown);

        double bounceChance = objMass / birdMass;
        
        if (bounceChance > 2.0) { 
            double bounceFactor = 0.3;
            if (overlapX < overlapY) {
                bird.setVelocityX(bird.getVelocityX() * -bounceFactor);
                bird.setX(bird.getX() + (dx > 0 ? 5 : -5));
            } else {
                bird.setVelocityY(bird.getVelocityY() * -bounceFactor);
                bird.setY(bird.getY() + (dy > 0 ? 5 : -5));
            }
        } else {
            if (overlapX < overlapY) {
                bird.setX(bird.getX() + (dx > 0 ? 5 : -5));
            } else {
                bird.setY(bird.getY() + (dy > 0 ? 5 : -5));
            }
        }
    }
}
