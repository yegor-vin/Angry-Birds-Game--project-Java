package levels;

import abilityStrategy.RedStrategy;
import objects.Red;
import objects.Obstacle;
import objects.Pig;
import gameEngine.Game;

public class Level2 extends Level {
    private int numberOfBirds;
    private int numberOfPigs;
    private int numberOfObstacles;

    public Level2(int numberOfBirds, int numberOfPigs, int numberOfObstacles, Game game) {
        super(game);
        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }

    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {

            if (i == 0) {
                getBirds().add(new Red((370), 880, 50.0, 50.0, 2, new RedStrategy(), this));
            }
        }

        for (int i = 0; i < numberOfPigs; i++) {
            if (i == 0) {
                getPigs().add(new Pig((1010), (840- 113), 70, 70, 3));

            } else {
                getPigs().add(new Pig((1010), (840 - 226), 70, 70, 3));

            }

        }

        for (int i = 0; i < numberOfObstacles; i++) {
            if (i < 2) {
                getObstacles().add(new Obstacle((1000 + 80 * i), 840, 13, 90, "Wood", 3.5));
            } else if (i > 2 && i < 5) {
                if (i == 3) {
                    getObstacles().add(new Obstacle((1000), (840 - 113), 13, 90, "Wood", 3.5));
                } else {
                    getObstacles().add(new Obstacle((1000 + 80), (840 - 113), 13, 90, "Wood", 3.5));
                }
            } else if (i == 2) {
                getObstacles().add(new Obstacle((1000), (840 - 100), 90, 13, "Wood", 3.5));

            } else if (i == 5) {
                getObstacles().add(new Obstacle(1000, (840 - 226), 90, 13, "Wood", 3.5));

            } else if (i < 8 && i > 5) {
                if (i == 6) {
                    getObstacles().add(new Obstacle((1000), (840 - 226), 13, 90, "Wood", 3.5));

                } else {
                    getObstacles().add(new Obstacle((1000 + 80), (840 - 226), 13, 90, "Wood", 3.5));

                }

            } else if (i == 8) {
                getObstacles().add(new Obstacle((1000), (840 - 339), 90, 13, "Wood", 3.5));

            }
        }
    }

}
