package tests;

import gameEngine.PhysicsEngine;
import javafx.application.Platform;
import objects.Bird;
import objects.Red;
import objects.Slingshot;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SlingshotTest {

    private Slingshot slingshot;
    private Bird bird;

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
        // Initialize slingshot at (500, 500) with width 100, height 100
        slingshot = new Slingshot(500, 500, 100, 100);
        // We can use a real Red bird since Platform is initialized
        bird = new Red(0, 0, 50, 50, 1.0, null);
    }

    @Test
    void testSetBird() {
        slingshot.setBird(bird);

        assertEquals(470, bird.getX(), 0.01);
        assertEquals(330, bird.getY(), 0.01);
    }

    @Test
    void testOnMousePressedInRange() {
        slingshot.setBird(bird);

        slingshot.onMousePressed(475, 335);

        slingshot.onMouseDragged(400, 300);
        assertEquals(400, bird.getX(), 0.01);
    }

    @Test
    void testOnMousePressedOutOfRange() {
        slingshot.setBird(bird);

        slingshot.onMousePressed(0, 0);
        slingshot.onMouseDragged(100, 100);

        assertEquals(470, bird.getX(), 0.01);
    }

    @Test
    void testOnMouseDraggedClamping() {
        slingshot.setBird(bird);
        slingshot.onMousePressed(470, 330);
        

        slingshot.onMouseDragged(470, 0);
        

        assertEquals(230, bird.getY(), 0.01);
        assertEquals(470, bird.getX(), 0.01);
    }

    @Test
    void testOnMouseReleasedLaunchesBird() {
        slingshot.setBird(bird);
        slingshot.onMousePressed(470, 330);
        

        slingshot.onMouseDragged(400, 300);
        
        slingshot.onMouseReleased();

        assertEquals(560, bird.getVelocityX(), 0.01);
        assertEquals(240, bird.getVelocityY(), 0.01);
        assertTrue(bird.getIsLaunched());
    }

    @Test
    void testOnMouseReleasedClearsLoadedBird() {
        slingshot.setBird(bird);
        slingshot.onMousePressed(470, 330);
        slingshot.onMouseReleased();
        

        slingshot.onMousePressed(470, 330);

        double launchX = bird.getX();
        slingshot.onMouseDragged(100, 100);
        assertEquals(launchX, bird.getX());
    }
}
