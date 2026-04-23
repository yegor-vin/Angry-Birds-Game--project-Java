package tests;

import Exceptions.IllegalLevelParameterException;
import javafx.application.Platform;
import levels.Level1;
import objects.Pig;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import objects.Bird;

import static org.junit.jupiter.api.Assertions.*;

class LevelTest {

    @Test
    void levelConstructor_negativeValues_throwsException() {
        assertThrows(IllegalLevelParameterException.class, () -> {
            new Level1(-1, 2, 3);
        });
    }

    @Test
    void levelWinTest_allPigsDead() throws IllegalLevelParameterException {
        Level1 level = new Level1(2, 2, 3);
        level.initLevel();
        for (Pig pig : level.getPigs()) {
            pig.takeDamage(150);
        }

        boolean condition = level.checkWinCondition();
        assertTrue(condition);
    }

    @Test
    void levelWinTest_allPigsAlive() throws IllegalLevelParameterException {
        Level1 level = new Level1(2, 2, 3);
        level.initLevel();
        for (Pig pig : level.getPigs()) {
            pig.takeDamage(10);
        }

        boolean condition = level.checkWinCondition();
        assertFalse(condition);
    }

    @Test
    void levelLoseTest_noBirds_noPigs() throws IllegalLevelParameterException {
        Level1 level = new Level1(0, 0, 3);
        level.initLevel();

        boolean condition = level.checkLoseCondition();

        assertFalse(condition);
    }

    @Test
    void levelLoseTest_noBirds_PigsAlive() throws IllegalLevelParameterException {
        Level1 level = new Level1(0, 3, 3);
        level.initLevel();

        boolean condition = level.checkLoseCondition();

        assertTrue(condition);
    }

    @Test
    void levelLoseTest_BirdsExist_noPigs() throws IllegalLevelParameterException {
        Level1 level = new Level1(2, 0, 3);
        level.initLevel();

        boolean condition = level.checkLoseCondition();

        assertFalse(condition);
    }


    @Test
    void levelNextBirdTest_BirdExists() throws IllegalLevelParameterException {
        Level1 level = new Level1(2, 2, 3);
        level.initLevel();

        Bird bird1 = level.nextBird();

        assertEquals(bird1, level.getBirds().get(0));

    }

    @Test
    void levelNextBirdTest_NoBirds() throws IllegalLevelParameterException {
        Level1 level = new Level1(0, 2, 3);
        level.initLevel();

        Bird bird1 = level.nextBird();

        assertEquals(bird1, null);

    }

    @Test
    void levelScoreAddTest() throws IllegalLevelParameterException{
        Level1 level = new Level1(0, 2, 3);

        level.addScore(10);
        int score = level.getScore();

        assertEquals(10, score);

    }

    @AfterAll
    static void tearDown() {
        Platform.exit();
    }
}
