package tests;

import javafx.application.Platform;
import objects.Pig;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

public class PigTest {

    private Pig pig;

    @BeforeAll
    static void initJFX() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException e) {
            latch.countDown();
        }
        latch.await();
    }

    @BeforeEach
    void setUp() {
        pig = new Pig(100, 100, 50, 50, 1.0, false);
    }

    @Test
    void testTakeDamage() {

        pig.takeDamage(50);
        assertFalse(pig.isDead());

        pig.takeDamage(50);
        assertFalse(pig.isDead());
    }

    @Test
    void testIsDeadAfterExactDamage() {

        pig.takeDamage(150);
        assertTrue(pig.isDead());
    }

    @Test
    void testIsDeadAfterOverDamage() {

        pig.takeDamage(200);
        assertTrue(pig.isDead());
    }

    @Test
    void testKingPigInitialization() {
        Pig kingPig = new Pig(100, 100, 50, 50, 1.0, true);

        kingPig.takeDamage(150);
        assertTrue(kingPig.isDead());
    }
}
