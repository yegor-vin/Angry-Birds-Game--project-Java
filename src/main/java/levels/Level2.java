package levels;


import Exceptions.IllegalLevelParameterException;
import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import objects.*;

/**
 * Concrete implementation of a game level 2.
 * <p>
 * This class defines the initial configuration of Level 2, including
 * the number and placement of birds, pigs, and obstacles.
 * <p>
 * The level uses {@link Red} and {@link Chuck} birds with a {@link SpeedStrategy},
 * and constructs a predefined obstacle structure made of wooden elements.
 * <p>
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level2 extends Level {
    /**
     * Number of birds available to the player
     */
    private int numberOfBirds;
    /**
     * Number of pigs in the level
     */
    private int numberOfPigs;
    /**
     * Number of obstacles in the level
     */
    private int numberOfObstacles;


    /**
     * Constructs a Level2 instance with the specified number of birds, pigs, and obstacles.
     *
     * This constructor validates input parameters to ensure that the level is created
     * in a consistent and valid state. Negative values are not allowed and will result
     * in an exception.
     *
     * @param numberOfBirds      the number of birds available to the player
     * @param numberOfPigs       the number of pigs present in the level
     * @param numberOfObstacles  the number of obstacles placed in the level
     *
     * @throws IllegalLevelParameterException if any of the provided parameters are negative
     */
    public Level2(int numberOfBirds, int numberOfPigs, int numberOfObstacles) throws IllegalLevelParameterException {

        if (numberOfBirds < 0 || numberOfPigs < 0 || numberOfObstacles < 0) {
            throw new IllegalLevelParameterException("Parameters can't be negative");
        }

        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }

    /**
     * Initializes the level by creating and positioning all game entities, overrides the Level class method "initLevel".
     * <p>
     * This includes:
     * - Spawning birds at the starting position
     * - Placing pigs at predefined coordinates
     * - Constructing a multi-layer obstacle structure
     * <p>
     * Obstacles are arranged using conditional logic to form a vertical
     * structure composed of wooden elements.
     */
    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            if (i < 2) {
                getBirds().add(new Chuck((370 - i * 50), 870, 55.0, 55.0, 2, new SpeedStrategy(), this));
            } else if (i == 2) {
                getBirds().add(new Red((370 - 100), 880, 50.0, 50.0, 2, this));
            }
        }

        for (int i = 0; i < numberOfPigs; i++) {
            switch (i) {
                case 0:
                    getPigs().add(new Pig((1015), (840), 70, 70, 3, false));
                    break;
                case 1:
                    getPigs().add(new Pig((1015), (840 - 177), 70, 70, 3, false));
                    break;
                case 2:
                    getPigs().add(new Pig((1015), (840 - 285), 70, 70, 3, false));
                    break;
            }

        }

        for (int i = 0; i < numberOfObstacles; i++) {
            if (i < 2) {
                getObstacles().add(new Obstacle((1000 + 82 * i), 840, 13, 90, "Wood", 3.5));
            } else if (i > 2 && i < 5) {
                if (i == 3) {
                    getObstacles().add(new Obstacle((1000), (840 - 197), 13, 90, "Wood", 3.5));
                } else {
                    getObstacles().add(new Obstacle((1000 + 82), (840 - 197), 13, 90, "Wood", 3.5));
                }
            } else if (i == 2) {
                getObstacles().add(new Obstacle((1000), (840 - 105), 97, 13, "Wood", 3.5));

            } else if (i == 5) {
                getObstacles().add(new Obstacle(1000, (840 - 212), 97, 13, "Wood", 3.5));

            } else if (i < 8 && i > 5) {
                if (i == 6) {
                    getObstacles().add(new Obstacle((1000), (840 - 305), 13, 90, "Wood", 3.5));

                } else {
                    getObstacles().add(new Obstacle((1000 + 82), (840 - 305), 13, 90, "Wood", 3.5));

                }

            } else if (i == 8) {
                getObstacles().add(new Obstacle((1000), (840 - 320), 97, 13, "Wood", 3.5));

            }
        }
    }

}
