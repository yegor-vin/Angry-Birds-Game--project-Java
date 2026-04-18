package levels;

import java.util.List;
import java.util.ArrayList;

import gameEngine.PhysicsEngine;
import javafx.scene.paint.Color;
import objects.Bird;
import objects.Pig;
import objects.Obstacle;
import javafx.scene.canvas.GraphicsContext;
import objects.Slingshot;


public abstract class Level {

    private List<Bird> birds;
    private List<Pig> pigs;
    private List<Obstacle> obstacles;
    private int score;
    private int currentBirdIndex;
    private double groundLevel = 940;
    private Slingshot slingshot;
    private List<Bird> newBirds = new ArrayList<>();
    private List<ExplosionEffect> explosions = new ArrayList<>();

    public Level() {
        birds = new ArrayList<>();
        pigs = new ArrayList<>();
        obstacles = new ArrayList<>();
        score = 0;
        currentBirdIndex = 0;

    }

    public void update(PhysicsEngine physicsEngine) {


        for (Bird bird : birds) {
            physicsEngine.update(bird, this);
        }

        birds.addAll(newBirds);
        newBirds.clear();

        for (int i = 0; i < pigs.size(); i++) {
            if (pigs.get(i).isDead()) {
                pigs.remove(i);
                addScore(500);
                i--;
            }
        }
        for (int i = 0; i < obstacles.size(); i++) {
            if (obstacles.get(i).isDead()) {

                switch(obstacles.get(i).getType()) {
                    case "Glass":
                        addScore(100);
                        break;
                    case "Wood":
                        addScore(200);
                        break;
                    case "Stone":
                        addScore(300);
                        break;
                }
                obstacles.remove(i);
                i--;
            }
        }

        explosions.removeIf(ExplosionEffect::isFinished);

    }


    public boolean checkWinCondition() {
        for (Pig pig : pigs) {
            if (!pig.isDead()) {

                return false;
            }
        }
        return true;
    }

    public boolean checkLoseCondition() {
        int launchableBirdsCount = 0;
        for (Bird bird : birds) {
            if (bird.canBeLaunched()) {
                launchableBirdsCount++;
            }
        }

        return currentBirdIndex >= launchableBirdsCount && !checkWinCondition();
    }

    public Bird nextBird() {
        while (currentBirdIndex < birds.size()) {
            Bird next = birds.get(currentBirdIndex);
            currentBirdIndex++;

            if (next.canBeLaunched()) {
                return next;
            }
        }
        return null;
    }

    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public double getGroundLevel() {
        return groundLevel;
    }

    public void resetLevel() {
        currentBirdIndex = 0;
        birds.clear();
        pigs.clear();
        obstacles.clear();
        score = 0;
        explosions.clear();
        resetSlingshot();

    }

    public List<Bird> getBirds() {
        return birds;
    }

    public List<Pig> getPigs() {
        return pigs;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public void setSlingshot(Slingshot slingshot) {
        this.slingshot = slingshot;
    }

    public void resetSlingshot() {
        this.slingshot = null;
    }

    public void addBird(Bird bird) {
        newBirds.add(bird);
    }
    
    public void addExplosion(double x, double y, double radius) {
        explosions.add(new ExplosionEffect(x, y, radius));
    }

    public abstract void initLevel();

    public void drawObject(GraphicsContext g) {
        for (Bird bird : birds) {
            bird.draw(g);
        }
        for (Pig pig : getPigs()) {
            pig.draw(g);
        }

        slingshot.draw(g);

        for (Obstacle o : getObstacles()) {
            o.draw(g);
        }


        for (ExplosionEffect e : explosions) {
            e.draw(g);
        }
    }


    private static class ExplosionEffect {
        private double x, y, radius;
        private double currentRadius = 0;
        private double alpha = 1.0;
        private long startTime;
        private long duration = 100;

        public ExplosionEffect(double x, double y, double radius) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.startTime = System.currentTimeMillis();
        }

        public void draw(GraphicsContext g) {
            long elapsed = System.currentTimeMillis() - startTime;
            double progress = (double) elapsed / duration;

            if (progress > 1.0) progress = 1.0;

            currentRadius = radius * progress;
            alpha = 1.0 - progress;

            g.setGlobalAlpha(alpha);
            g.setFill(Color.BLACK);
            g.fillOval(x - currentRadius, y - currentRadius, currentRadius * 2, currentRadius * 2);
            g.setStroke(Color.YELLOW);
            g.setLineWidth(3);
            g.strokeOval(x - currentRadius, y - currentRadius, currentRadius * 2, currentRadius * 2);
            g.setGlobalAlpha(1.0);
        }

        public boolean isFinished() {
            return System.currentTimeMillis() - startTime > duration;
        }
    }
}
