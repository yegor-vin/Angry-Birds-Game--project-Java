package levels;


import Exceptions.IllegalLevelParameterException;
import objects.Blue;
import objects.Obstacle;
import objects.Pig;
import abilityStrategy.SplitStrategy;


/**
 * Concrete implementation of a game level 1.
 * <p>
 * This class defines the initial configuration of Level 1, including
 * the number and placement of birds, pigs, and obstacles.
 * <p>
 * The level uses {@link Blue} birds with a {@link SplitStrategy},
 * and constructs a predefined obstacle structure made of glass elements.
 * <p>
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level1 extends Level {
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
     * Constructs a Level1 instance with the specified number of birds, pigs, and obstacles.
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
    public Level1(int numberOfBirds, int numberOfPigs, int numberOfObstacles) throws IllegalLevelParameterException {
        super();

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
     * structure composed of glass elements.
     */
    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            getBirds().add(new Blue((370 - i * 50), 880, 60.0, 60.0, 1, new SplitStrategy(), this));
        }

        for (int i = 0; i < numberOfPigs; i++) {
            if (i == 0) {
                getPigs().add(new Pig((1010), (840), 70, 70, 3, false));

            } else {
                getPigs().add(new Pig((1100), (840 - 170), 70, 70, 3, false));

            }

        }

        for (int i = 0; i < numberOfObstacles; i++) {
            if (i < 2) {
                getObstacles().add(new Obstacle((1000 + 80 * i), 840, 10, 90, "Glass", 1.5));
            } else if (i > 2 && i < 5) {
                if (i == 3) {
                    getObstacles().add(new Obstacle((1000 + 90), 840, 10, 90, "Glass", 1.5));
                } else {
                    getObstacles().add(new Obstacle((1000 + 170), 840, 10, 90, "Glass", 1.5));
                }
            } else if (i == 2) {
                getObstacles().add(new Obstacle((1000), (840 - 92), 90, 10, "Glass", 1.5));

            } else if (i == 5) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 92), 90, 10, "Glass", 1.5));

            } else if (i < 8 && i > 5) {
                if (i == 6) {
                    getObstacles().add(new Obstacle((1000 + 90), (840 - 190), 10, 90, "Glass", 1.5));

                } else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 190), 10, 90, "Glass", 1.5));

                }

            } else if (i == 8) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 200), 90, 10, "Glass", 1.5));

            } else if (i > 8 && i < 11) {
                if (i == 9) {
                    getObstacles().add(new Obstacle((1000 + 90), (840 - 290), 10, 90, "Glass", 1.5));

                } else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 290), 10, 90, "Glass", 1.5));

                }

            } else if (i == 11) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 330), 90, 10, "Glass", 1.5));

            }

        }
    }

}
