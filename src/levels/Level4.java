package levels;

import abilityStrategy.ExplodeStrategy;
import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import objects.*;
import gameEngine.Game;

public class Level4 extends Level {
    private int numberOfBirds;
    private int numberOfPigs;
    private int numberOfObstacles;

    public Level4(int numberOfBirds, int numberOfPigs, int numberOfObstacles) {
        this.numberOfBirds = numberOfBirds;
        this.numberOfPigs = numberOfPigs;
        this.numberOfObstacles = numberOfObstacles;

    }

    @Override
    public void initLevel() {
        for (int i = 0; i < numberOfBirds; i++) {
            if (i == 0) {
                getBirds().add(new Chuck((370), 870, 55.0, 55.0, 2, new SpeedStrategy(), this));

            } else if (i == 1) {
                getBirds().add(new Bomb((370 - 60), 870, 55.0, 55.0, 5, new ExplodeStrategy(), this));
            } else if (i == 2) {
                getBirds().add(new Bomb((370 - 120), 870, 55.0, 55.0, 5, new ExplodeStrategy(), this));

            }

        }

        for (int i = 0; i < numberOfPigs; i++) {
            switch (i) {
                case 0:
                    getPigs().add(new Pig((1019 + 87), (840), 70, 70, 3));
                    break;
                case 1:
                    getPigs().add(new Pig((1015 + 48), (840 - 180), 70, 70, 3));
                    break;
                case 2:
                    getPigs().add(new Pig((1019), (840), 70, 70, 3));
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
