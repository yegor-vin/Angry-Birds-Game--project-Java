package levels;


import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import objects.Chuck;
import objects.Red;
import objects.Obstacle;
import objects.Pig;
import gameEngine.Game;

public class Level2 extends Level {
    private int numberOfBirds;
    private int numberOfPigs;
    private int numberOfObstacles;

    public Level2(int numberOfBirds, int numberOfPigs, int numberOfObstacles) {
        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }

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
                    getPigs().add(new Pig((1015), (840), 70, 70, 3));
                    break;
                case 1:
                    getPigs().add(new Pig((1015), (840 - 177), 70, 70, 3));
                    break;
                case 2:
                    getPigs().add(new Pig((1015), (840 - 285), 70, 70, 3));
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
