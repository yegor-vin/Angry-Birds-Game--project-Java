package levels;

import java.util.List;
import java.util.ArrayList;

import gameEngine.PhysicsEngine;
import objects.Bird;
import objects.Pig;
import objects.Obstacle;
import javafx.scene.canvas.GraphicsContext;
import objects.Slingshot;
import gameEngine.Game;

public abstract class Level {

    private List<Bird> birds;
    private List<Pig> pigs;
    private List<Obstacle> obstacles;
    private int score;
    private int currentBirdIndex;
    private double groundLevel = 940;
    private Slingshot slingshot;
    private List<Bird> newBirds = new ArrayList<>();
    private Game game;


    public Level(Game game) {
        birds = new ArrayList<>();
        pigs = new ArrayList<>();
        obstacles = new ArrayList<>();
        score = 0;
        currentBirdIndex = 0;
        this.game = game;
    }

    public void update(PhysicsEngine physicsEngine) {


        for (Bird bird : birds) {
            physicsEngine.update(bird, this);
        }

        birds.addAll(newBirds);
        newBirds.clear();


        pigs.removeIf(pig -> pig.isDead());
        obstacles.removeIf(obstacle -> obstacle.isDead());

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
        // Use all launchable birds and no pigs killed means loss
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
    }

}
