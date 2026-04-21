package levels;

import Exceptions.IllegalLevelParameterException;
import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import objects.*;

/**
 * Concrete implementation of a game level 3.
 * <p>
 * This class defines the initial configuration of Level 3, including
 * the number and placement of birds, pigs, and obstacles.
 * <p>
 * The level uses {@link Red}, {@link Chuck} and {@link Blue} birds with a {@link SpeedStrategy} and {@link SplitStrategy},
 * and constructs a predefined obstacle structure made of wooden and glass elements.
 * <p>
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level3 extends Level {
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
     * Constructs a Level3 instance with the specified number of birds, pigs, and obstacles.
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
    public Level3(int numberOfBirds, int numberOfPigs, int numberOfObstacles) throws IllegalLevelParameterException {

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
     * structure composed of wooden and glass elements.
     */
    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            switch (i) {
                case 0:
                    getBirds().add(new Blue(370, 870, 60.0, 60.0, 1, new SplitStrategy(), this));
                    break;
                case 1:
                    getBirds().add(new Red((370 - 60), 880, 50.0, 50.0, 2.5, this));
                    break;
                case 2:
                    getBirds().add(new Chuck((370 - 120), 870, 55.0, 55.0, 2.5, new SpeedStrategy(), this));
                    break;
                case 3:
                    getBirds().add(new Chuck((370 - 180), 870, 55.0, 55.0, 2.5, new SpeedStrategy(), this));
                    break;
            }
        }

        for (int i = 0; i < numberOfPigs; i++) {
            switch (i) {
                case 0:
                    getPigs().add(new Pig((1015 + 83), (840), 70, 70, 3, false));
                    break;
                case 1:
                    getPigs().add(new Pig((1015 + 48), (840 - 177), 70, 70, 3, false));
                    break;
                case 2:
                    getPigs().add(new Pig((1015 + 131), (840 - 177), 70, 70, 3, false));
                    break;
                case 3:
                    getPigs().add(new Pig((1012 + 87), (840 - 400), 70, 70, 3, false));
                    break;
            }

        }

        for (int i = 0; i < numberOfObstacles; i++) {
            if (i < 2) {
                getObstacles().add(new Obstacle((1000 + 83 * i), 840, 13, 90, "Wood", 3.5));
            } else if (i > 2 && i < 5) {
                if (i == 3) {
                    getObstacles().add(new Obstacle((1000 + 174), 840, 13, 90, "Wood", 3.5));
                } else {
                    getObstacles().add(new Obstacle((1000 + 259), 840, 13, 90, "Wood", 3.5));
                }
            } else if (i == 2) {
                getObstacles().add(new Obstacle((1000), (840 - 105), 90, 13, "Wood", 3.5));

            } else if (i == 5) {
                getObstacles().add(new Obstacle((1000 + 91), (840 - 105), 90, 13, "Wood", 3.5));

            } else if (i == 6) {
                getObstacles().add(new Obstacle((1000 + 182), (840 - 105), 90, 13, "Wood", 3.5));

            } else if (i > 6 && i < 10) {
                if (i == 7) {
                    getObstacles().add(new Obstacle((1000 + 48), (840 - 199), 13, 90, "Wood", 3.5));

                } else if (i == 8) {
                    getObstacles().add(new Obstacle((1000 + 131), (840 - 199), 13, 90, "Wood", 3.5));

                } else {
                    getObstacles().add(new Obstacle((1000 + 214), (840 - 199), 13, 90, "Wood", 3.5));

                }
            } else if (i == 10) {
                getObstacles().add(new Obstacle((1000 + 48), (840 - 304), 90, 13, "Wood", 3.5));
            } else if (i == 11) {
                getObstacles().add(new Obstacle((1000 + 139), (840 - 304), 90, 13, "Wood", 3.5));
            } else if (i > 11 && i < 14) {
                if (i == 12) {
                    getObstacles().add(new Obstacle((1000 + 87), (840 - 396), 10, 90, "Glass", 1.5));

                }
                if (i == 13) {
                    getObstacles().add(new Obstacle((1000 + 167), (840 - 396), 10, 90, "Glass", 1.5));

                }

            } else if (i == 14) {
                getObstacles().add(new Obstacle((1000 + 87), (840 - 411), 90, 10, "Glass", 1.5));

            }
        }
    }

}



