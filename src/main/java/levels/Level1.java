package levels;


import objects.Blue;
import objects.Obstacle;
import objects.Pig;
import abilityStrategy.SplitStrategy;


/**
 * Concrete implementation of a game level 1.
 *
 * This class defines the initial configuration of Level 1, including
 * the number and placement of birds, pigs, and obstacles.
 *
 * The level uses {@link Blue} birds with a {@link SplitStrategy},
 * and constructs a predefined obstacle structure made of glass elements.
 *
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level1 extends Level {
    /** Number of birds available to the player */
    private int numberOfBirds;
    /** Number of pigs in the level */
    private int numberOfPigs;
    /** Number of obstacles in the level */
    private int numberOfObstacles;


    /**
     * Constructs Level 1 with the specified configuration.
     *
     * @param numberOfBirds      number of birds to initialize
     * @param numberOfPigs       number of pigs to initialize
     * @param numberOfObstacles  number of obstacles to initialize
     */
    public Level1(int numberOfBirds, int numberOfPigs, int numberOfObstacles) {
        super();
        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }



    /**
     * Initializes the level by creating and positioning all game entities, overrides the Level class method "initLevel".
     *
     * This includes:
     * - Spawning birds at the starting position
     * - Placing pigs at predefined coordinates
     * - Constructing a multi-layer obstacle structure
     *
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
                getObstacles().add(new Obstacle((1000 + 90), (840-190), 10, 90, "Glass", 1.5));

                }else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 190), 10, 90, "Glass", 1.5));

                }

            }
            else if (i == 8) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 200), 90, 10, "Glass", 1.5));

            }

            else if (i > 8 && i < 11) {
                if (i == 9) {
                    getObstacles().add(new Obstacle((1000 + 90), (840-290), 10, 90, "Glass", 1.5));

                }else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 290), 10, 90, "Glass", 1.5));

                }

            }
            else if (i == 11) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 330), 90, 10, "Glass", 1.5));

            }

        }
    }

}
