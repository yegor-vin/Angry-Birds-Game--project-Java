package levels;

import abilityStrategy.ExplodeStrategy;
import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import objects.*;

/**
 * Concrete implementation of a game level 4.
 *
 * This class defines the initial configuration of Level 4, including
 * the number and placement of birds, pigs, and obstacles.
 *
 * The level uses {@link Bomb} and {@link Chuck} birds with a {@link SpeedStrategy} and {@link ExplodeStrategy},
 * and constructs a predefined obstacle structure made of stones and wooden elements.
 *
 * The layout and composition of entities are determined by the parameters
 * provided to the constructor.
 */
public class Level4 extends Level {
    /** Number of birds available to the player */
    private int numberOfBirds;
    /** Number of pigs in the level */
    private int numberOfPigs;
    /** Number of obstacles in the level */
    private int numberOfObstacles;

    /**
     * Constructs Level 4 with the specified configuration.
     *
     * @param numberOfBirds      number of birds to initialize
     * @param numberOfPigs       number of pigs to initialize
     * @param numberOfObstacles  number of obstacles to initialize
     */
    public Level4(int numberOfBirds, int numberOfPigs, int numberOfObstacles) {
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
     * structure composed of stones and wooden elements.
     */
    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            if (i == 0) {
                getBirds().add(new Chuck((370), 870, 55.0, 55.0, 2, new SpeedStrategy(), this));

            } else if (i == 1) {
                getBirds().add(new Bomb((370 - 60), 870, 60.0, 60.0, 5, new ExplodeStrategy(), this));
            } else if (i == 2) {
                getBirds().add(new Bomb((370 - 120), 870, 60.0, 60.0, 5, new ExplodeStrategy(), this));

            }

        }

        for (int i = 0; i < numberOfPigs; i++) {
            switch (i) {
                case 0:
                    getPigs().add(new Pig((1019 + 87), (840), 70, 70, 3, false));
                    break;
                case 1:
                    getPigs().add(new Pig((1015 + 48), (840 - 180), 70, 70, 3, false));
                    break;
                case 2:
                    getPigs().add(new Pig((1019), (840), 70, 70, 3, false));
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
                    getObstacles().add(new Obstacle((1000 + 44), (840 - 202), 13, 90, "Wood", 3.5));

                } else if (i == 6) {
                    getObstacles().add(new Obstacle((1000 + 135), (840 - 202), 13, 90, "Wood", 3.5));

                } else if (i == 7) {
                    getObstacles().add(new Obstacle((1000 + 44), (840 - 217), 105, 13, "Wood", 3.5));

                }
            }
        }
    }

}
