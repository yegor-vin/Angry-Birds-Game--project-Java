package levels;

import Exceptions.IllegalLevelParameterException;
import abilityStrategy.ExplodeStrategy;
import objects.*;


/**
 * Concrete implementation of a game level 5.
 * <p>
 * This class defines the initial configuration of Level 5, including
 * the number and placement of birds, pigs, and obstacles.
 * <p>
 * The level uses {@link Bomb} and {@link Terence} birds with a {@link ExplodeStrategy},
 * and constructs a predefined obstacle structure made of stone elements.
 * <p>
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level5 extends Level {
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
     * Constructs a Level5 instance with the specified number of birds, pigs, and obstacles.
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
    public Level5(int numberOfBirds, int numberOfPigs, int numberOfObstacles) throws IllegalLevelParameterException {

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
     * structure composed of stone elements.
     * <p>
     * As this level is final, it includes special pig (king pig)
     */
    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            if (i < 2) {
                getBirds().add(new Bomb((370 - 60 * i), 870, 60.0, 60.0, 5, new ExplodeStrategy(), this));

            } else if (i == 2) {
                getBirds().add(new Terence((370 - 130), (870 - 5), 65.0, 65.0, 8, this));

            } else {
                getBirds().add(new Terence((370 - 200), (870 - 5), 65.0, 65.0, 8, this));

            }

        }

        for (int i = 0; i < numberOfPigs; i++) {
            switch (i) {
                case 0:
                    getPigs().add(new Pig((1019 + 87), (840), 70, 70, 3, false));
                    break;
                case 1:
                    getPigs().add(new Pig((1019 + 87), (840 - 180), 70, 70, 3, false));
                    break;
                case 2:
                    getPigs().add(new Pig((1019 + 87), (840 - 360), 70, 70, 3, false));
                    break;
                case 3:
                    getPigs().add(new Pig((1455), (840 - 160), 100, 100, 5, true));
                    break;
            }

        }

        for (int i = 0; i < numberOfObstacles; i++) {
            if (i < 2) {
                getObstacles().add(new Obstacle((1000 + 87 * i), 840, 17, 90, "Stone", 10));
            } else if (i == 3) {
                getObstacles().add(new Obstacle((1000 + 178), 840, 17, 90, "Stone", 10));
            } else if (i == 2) {
                getObstacles().add(new Obstacle((1000), (840 - 110), 97, 17, "Stone", 10));
            } else if (i == 4) {
                getObstacles().add(new Obstacle((1000 + 98), (840 - 110), 97, 17, "Stone", 10));
            } else if (i > 4 && i < 8) {
                if (i == 5) {
                    getObstacles().add(new Obstacle((1000), (840 - 202), 17, 90, "Stone", 10));

                } else if (i == 6) {
                    getObstacles().add(new Obstacle((1000 + 87), (840 - 202), 17, 90, "Stone", 10));

                } else if (i == 7) {
                    getObstacles().add(new Obstacle((1000), (840 - 223), 97, 17, "Stone", 10));

                }
            } else if (i == 8) {
                getObstacles().add(new Obstacle((1000 + 178), (840 - 202), 17, 90, "Stone", 10));
            } else if (i == 9) {
                getObstacles().add(new Obstacle((1000 + 98), (840 - 223), 97, 17, "Stone", 10));

            } else if (i > 9 && i < 13) {
                if (i == 10) {
                    getObstacles().add(new Obstacle((1000), (840 - 315), 17, 90, "Stone", 10));

                } else if (i == 11) {
                    getObstacles().add(new Obstacle((1000 + 87), (840 - 315), 17, 90, "Stone", 10));

                } else if (i == 12) {
                    getObstacles().add(new Obstacle((1000), (840 - 336), 97, 17, "Stone", 10));

                }
            } else if (i == 13) {
                getObstacles().add(new Obstacle((1000 + 178), (840 - 315), 17, 90, "Stone", 10));
            } else if (i == 14) {
                getObstacles().add(new Obstacle((1000 + 98), (840 - 336), 97, 17, "Stone", 10));

            } else if (i == 15) {
                getObstacles().add(new Obstacle((1450), 840, 100, 80, "Stone", 15));

            }
        }
    }

}

