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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract base class representing a game level.
 * <p>
 * A level encapsulates all game entities (birds, pigs, obstacles),
 * game state (score, current bird), and core gameplay logic such as
 * updating physics, checking win/lose conditions, and rendering objects.
 * <p>
 * Concrete level implementations must extend this class and provide
 * initialization logic via {@link #initLevel()}.
 * <p>
 * This class follows a centralized game loop design, where the {@link #update(PhysicsEngine)}
 * method is called repeatedly to advance the simulation.
 */
public abstract class Level {
    /**
     * List of all birds in the level
     */
    private List<Bird> birds;
    /**
     * List of all pigs in the level
     */
    private List<Pig> pigs;
    /**
     * List of all obstacles in the level
     */
    private List<Obstacle> obstacles;
    /**
     * Current score
     */
    private int score;
    /**
     * Index of next bird to launch
     */
    private int currentBirdIndex;
    /**
     * Coordinate representing the ground level
     */
    private double groundLevel = 940;
    /**
     * Slingshot used to launch birds
     */
    private Slingshot slingshot;
    /**
     * Temporary list for newly spawned birds
     */
    private List<Bird> newBirds = new ArrayList<>();
    /**
     * List of explosion effects
     */
    private List<ExplosionEffect> explosions = new ArrayList<>();
    /**
     * Event logger for logging events
     */
    private Logger logger = LoggerFactory.getLogger(Slingshot.class);



    /**
     * Constructs a new level with empty entity collections
     * and default initial state.
     */
    public Level() {
        birds = new ArrayList<>();
        pigs = new ArrayList<>();
        obstacles = new ArrayList<>();
        score = 0;
        currentBirdIndex = 0;

    }

    /**
     * Updates the state of the level.
     *
     * Applies physics to all birds, processes collisions and removals,
     * updates score, and manages temporary effects such as explosions.
     *
     * @param physicsEngine the physics engine used to update object motion
     */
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
                logger.debug("Pig destroyed");
            }
        }
        for (int i = 0; i < obstacles.size(); i++) {
            if (obstacles.get(i).isDead()) {

                switch (obstacles.get(i).getType()) {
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
                logger.debug("Obstacle destroyed");
            }
        }

        explosions.removeIf(ExplosionEffect::isFinished);

    }

    /**
     * Checks whether the player has won the level.
     *
     * @return true if all pigs are destroyed, false otherwise
     */
    public boolean checkWinCondition() {
        for (Pig pig : pigs) {
            if (!pig.isDead()) {

                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether the player has lost the level.
     *
     * @return true if no more birds can be launched and the level is not won
     */
    public boolean checkLoseCondition() {
        int launchableBirdsCount = 0;
        for (Bird bird : birds) {
            if (bird.canBeLaunched()) {
                launchableBirdsCount++;
            }
        }

        return currentBirdIndex >= launchableBirdsCount && !checkWinCondition();
    }

    /**
     * Returns the next available bird for launching.
     *
     * @return the next launchable bird, or null if none are available
     */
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

    /**
     * Adds points to the current score.
     *
     * @param points number of points to add
     */
    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public double getGroundLevel() {
        return groundLevel;
    }

    /**
     * Resets the level state to initial values.
     */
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

    /**
     * Resets the slingshot value to null.
     */
    public void resetSlingshot() {
        this.slingshot = null;
    }

    /**
     * Adds a new bird to be included in the next update cycle.
     *
     * @param bird the bird to add
     */
    public void addBird(Bird bird) {
        newBirds.add(bird);
    }

    /**
     * Creates ExplosionEffect object and adds it to explosions list.
     *
     * @param x      x-coordinate
     * @param y      y-coordinate
     * @param radius maximum explosion radius
     */
    public void addExplosion(double x, double y, double radius) {
        explosions.add(new ExplosionEffect(x, y, radius));
    }

    /**
     * Initializes level-specific objects and layout.
     * Must be implemented by subclasses.
     */
    public abstract void initLevel();


    /**
     * Renders all objects in the level.
     *
     * @param g the graphics context used for drawing
     */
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

    /**
     * Represents a short-lived explosion visual effect.
     * This effect is used to provide visual feedback when objects are destroyed.
     * It expands from a central point while gradually fading out over a fixed
     * duration.
     * <p>
     * The animation is time-based, using the system clock to calculate progress.
     * As time passes:
     * -The radius increases proportionally
     * -The opacity (alpha) decreases
     * <p>
     * This class is defined as a static inner class because it is only relevant
     * within the context of {@link Level} and does not depend on instance members
     * of the outer class.
     */
    private static class ExplosionEffect {
        /**
         * X-coordinate and Y-coordinate of the explosion center, maximum radius of explosion
         */
        private double x, y, radius;
        /**
         * Current radius based on animation progress
         */
        private double currentRadius = 0;
        /**
         * Current transparency value
         */
        private double alpha = 1.0;
        /**
         * Timestamp when the effect started
         */
        private long startTime;
        /**
         * Duration of the effect in milliseconds
         */
        private long duration = 100;


        /**
         * Constructs a new explosion effect at the specified position, with the given radius, sets starting time.
         *
         * @param x      x-coordinate of the explosion center
         * @param y      y-coordinate of the explosion center
         * @param radius maximum radius of the explosion
         */
        public ExplosionEffect(double x, double y, double radius) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.startTime = System.currentTimeMillis();
        }

        /**
         * Renders the explosion effect.
         * <p>
         * The effect expands and fades based on elapsed time since creation.
         * </p>
         *
         * @param g the graphics context used for drawing
         */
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

        /**
         * Determines whether the explosion effect has finished or not.
         *
         * @return true if the current time minus initial time is greater than duration , false otherwise
         */
        public boolean isFinished() {
            return System.currentTimeMillis() - startTime > duration;
        }
    }
}
