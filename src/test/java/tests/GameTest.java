package tests;

import gameEngine.Game;
import javafx.application.Platform;
import javafx.stage.Stage;
import levels.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private Game game;

    @BeforeAll
    static void initJFX() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException e) {
            // Platform already started
            latch.countDown();
        }
        latch.await();
    }

    @BeforeEach
    void setUp() throws Exception {
        runOnFxThread(() -> {
            game = new Game();
            Stage stage = new Stage();
            try {
                game.start(stage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Test
    void testSetLevel1() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel1();
            assertNotNull(game.getCurrentLevel());
            assertTrue(game.getCurrentLevel() instanceof Level1);
            assertNotNull(game.getCurrentBird());
        });
    }

    @Test
    void testSetLevel2() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel2();
            assertNotNull(game.getCurrentLevel());
            assertTrue(game.getCurrentLevel() instanceof Level2);
        });
    }

    @Test
    void testSetLevel3() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel3();
            assertNotNull(game.getCurrentLevel());
            assertTrue(game.getCurrentLevel() instanceof Level3);
        });
    }

    @Test
    void testSetLevel4() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel4();
            assertNotNull(game.getCurrentLevel());
            assertTrue(game.getCurrentLevel() instanceof Level4);
        });
    }

    @Test
    void testSetLevel5() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel5();
            assertNotNull(game.getCurrentLevel());
            assertTrue(game.getCurrentLevel() instanceof Level5);
        });
    }

    @Test
    void testStartNextLevelProgression() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel1();
            game.startNextLevel();
            assertTrue(game.getCurrentLevel() instanceof Level2);

            game.startNextLevel();
            assertTrue(game.getCurrentLevel() instanceof Level3);

            game.startNextLevel();
            assertTrue(game.getCurrentLevel() instanceof Level4);

            game.startNextLevel();
            assertTrue(game.getCurrentLevel() instanceof Level5);
        });
    }

    @Test
    void testRestartLevel() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel2();
            Object initialLevel = game.getCurrentLevel();
            game.restartLevel();
            Object restartedLevel = game.getCurrentLevel();

            assertNotNull(restartedLevel);
            assertTrue(restartedLevel instanceof Level2);
            assertNotSame(initialLevel, restartedLevel);
        });
    }

    @Test
    void testExitLevel() throws InterruptedException {
        runOnFxThread(() -> {
            game.setLevel1();
            assertNotNull(game.getCurrentLevel());

            game.exitLevel();
            assertNull(game.getCurrentLevel());
        });
    }

    @Test
    void testScreenTransitionsDoNotThrow() throws InterruptedException {
        runOnFxThread(() -> {
            assertDoesNotThrow(() -> game.selectMenuScreen());
            assertDoesNotThrow(() -> game.selectLevelScreen());
            assertDoesNotThrow(() -> game.setWinScreen());
            assertDoesNotThrow(() -> game.setLoseScreen());
        });
    }

    private void runOnFxThread(Runnable runnable) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                runnable.run();
            } finally {
                latch.countDown();
            }
        });
        latch.await();
    }
}
