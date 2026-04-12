package levels;

import levels.Level;
import objects.Blue;
import objects.Obstacle;
import objects.Pig;
import abilityStrategy.SplitStrategy;
import gameEngine.Game;


public class Level1 extends Level {
    private int numberOfBirds;
    private int numberOfPigs;
    private int numberOfObstacles;

    public Level1(int numberOfBirds, int numberOfPigs, int numberOfObstacles, Game game) {
        super(game);
        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }

    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            getBirds().add(new Blue((370 - i * 50), 880, 60.0, 60.0, 1, new SplitStrategy(), this));
        }

        for (int i = 0; i < numberOfPigs; i++) {
            if (i == 0) {
                getPigs().add(new Pig((1010), (840), 70, 70, 3));

            } else {
                getPigs().add(new Pig((1100), (840 - 100), 70, 70, 3));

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
                getObstacles().add(new Obstacle((1000), (840 - 90), 90, 10, "Glass", 1.5));

            } else if (i == 5) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 90), 90, 10, "Glass", 1.5));

            } else if (i < 8 && i > 5) {
                if (i == 6) {
                getObstacles().add(new Obstacle((1000 + 90), (840-100), 10, 90, "Glass", 1.5));

                }else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 100), 10, 90, "Glass", 1.5));

                }

            }
            else if (i == 8) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 200), 90, 10, "Glass", 1.5));

            }

            else if (i > 8 && i < 11) {
                if (i == 9) {
                    getObstacles().add(new Obstacle((1000 + 90), (840-200), 10, 90, "Glass", 1.5));

                }else {
                    getObstacles().add(new Obstacle((1000 + 170), (840 - 200), 10, 90, "Glass", 1.5));

                }

            }
            else if (i == 11) {
                getObstacles().add(new Obstacle((1000 + 90), (840 - 300), 90, 10, "Glass", 1.5));

            }

        }
    }

}
