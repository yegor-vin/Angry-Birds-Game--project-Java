package tests;

import gameEngine.PhysicsEngine;
import javafx.application.Platform;
import levels.Level;
import objects.Bird;
import objects.Obstacle;
import objects.Pig;
import objects.Red;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PhysicsEngineTest {

    private PhysicsEngine physicsEngine;
    private final double GRAVITY = 400; 
    private final double DELTA_TIME = 0.016; 

    @Mock
    private Level mockLevel;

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
        MockitoAnnotations.openMocks(this);
        physicsEngine = new PhysicsEngine();
        when(mockLevel.getGroundLevel()).thenReturn(940.0);
        when(mockLevel.getPigs()).thenReturn(new ArrayList<>());
        when(mockLevel.getObstacles()).thenReturn(new ArrayList<>());
    }

    @Test
    void testUpdate_BirdInFlight_AppliesGravityAndMotion() {
        Bird bird = new Red(400, 500, 60, 60, 2, mockLevel);
        bird.launch();
        bird.setVelocityX(300);
        bird.setVelocityY(300);

        physicsEngine.update(bird, mockLevel);

        assertEquals(404.8, bird.getX(), 0.0001);
        assertEquals(504.9024, bird.getY(), 0.0001);
        assertEquals(306.4, bird.getVelocityY(), 0.0001);
        assertEquals(300.0, bird.getVelocityX(), 0.0001);
    }

    @Test
    void testUpdate_BirdHitsGround_BouncesAndSlows() {
        when(mockLevel.getGroundLevel()).thenReturn(940.0);
        Bird bird = new Red(400, 940 - 60 - 0.5, 60, 60, 2, mockLevel); 
        bird.launch();
        bird.setVelocityX(100);
        bird.setVelocityY(100); 

        physicsEngine.update(bird, mockLevel);

        assertEquals(880.0, bird.getY(), 0.0001);
        assertEquals(-31.92, bird.getVelocityY(), 0.0001);
        assertEquals(95.0, bird.getVelocityX(), 0.0001);
        assertTrue(bird.getAbilityUse());
    }

    @Test
    void testUpdate_BirdHitsGround_VelocityBecomesZeroIfSmall() {
        when(mockLevel.getGroundLevel()).thenReturn(940.0);
        Bird bird = new Red(400, 940 - 60, 60, 60, 2, mockLevel);
        bird.launch();
        bird.setVelocityX(1.0); 
        bird.setVelocityY(1.0); 

        physicsEngine.update(bird, mockLevel);

        assertEquals(0.0, bird.getVelocityX(), 0.0001);
        assertEquals(0.0, bird.getVelocityY(), 0.0001);
    }

    @Test
    void testUpdate_BirdCollidesWithPig() {
        Bird bird = new Red(100, 100, 50, 50, 10, mockLevel);
        bird.launch();
        bird.setVelocityX(100);
        bird.setVelocityY(0);

        Pig pig = new Pig(120, 100, 50, 50, 5, false);
        List<Pig> pigs = new ArrayList<>();
        pigs.add(pig);
        when(mockLevel.getPigs()).thenReturn(pigs);

        physicsEngine.update(bird, mockLevel);

        assertFalse(pig.isDead());
        assertTrue(bird.getVelocityX() < 100.0);
    }

    @Test
    void testUpdate_BirdCollidesWithObstacle() {
        Bird bird = new Red(100, 100, 50, 50, 10, mockLevel);
        bird.launch();
        bird.setVelocityX(100);
        bird.setVelocityY(0);

        Obstacle obstacle = new Obstacle(120, 100, 50, 50, "Stone", 5); 
        List<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(obstacle);
        when(mockLevel.getObstacles()).thenReturn(obstacles);

        physicsEngine.update(bird, mockLevel);

        assertFalse(obstacle.isDead());
        assertTrue(bird.getVelocityX() < 100.0);
    }

    @Test
    void testUpdate_BirdNotLaunched_NoPhysicsApplied() {
        Bird bird = new Red(100, 100, 50, 50, 1, mockLevel);
        bird.setVelocityX(10);
        bird.setVelocityY(10);

        double initialX = bird.getX();
        double initialY = bird.getY();
        double initialVX = bird.getVelocityX();
        double initialVY = bird.getVelocityY();

        physicsEngine.update(bird, mockLevel);

        assertEquals(initialX, bird.getX(), 0.0001);
        assertEquals(initialY, bird.getY(), 0.0001);
        assertEquals(initialVX, bird.getVelocityX(), 0.0001);
        assertEquals(initialVY, bird.getVelocityY(), 0.0001);
    }

    @Test
    void testHandleChainReaction_UnsupportedPigFalls() {
        Pig floatingPig = new Pig(100, 500, 50, 50, 5, false);
        List<Pig> pigs = new ArrayList<>();
        pigs.add(floatingPig);
        when(mockLevel.getPigs()).thenReturn(pigs);

        physicsEngine.update(null, mockLevel);

        assertEquals(501.28, floatingPig.getY(), 0.0001);
    }

    @Test
    void testHandleChainReaction_SupportedObstacleDoesNotFall() {
        Obstacle supportedObstacle = new Obstacle(100, 940 - 50, 50, 50, "Wood", 5);
        List<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(supportedObstacle);
        when(mockLevel.getObstacles()).thenReturn(obstacles);

        physicsEngine.update(null, mockLevel);

        assertEquals(940 - 50, supportedObstacle.getY(), 0.0001);
    }

    @Test
    void testResolveCollision_TopBounceLogic() {
        Bird bird = new Red(100, 75, 50, 50, 1, mockLevel);
        bird.launch();
        bird.setVelocityX(10);
        bird.setVelocityY(10);

        Obstacle obstacle = new Obstacle(100, 120, 50, 50, "Glass", 1);
        List<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(obstacle);
        when(mockLevel.getObstacles()).thenReturn(obstacles);

        physicsEngine.update(bird, mockLevel);

        assertEquals(65.0, bird.getY(), 0.0001);
        assertEquals(-9.84, bird.getVelocityY(), 0.0001);
        assertEquals(11.5, bird.getVelocityX(), 0.0001);
    }
}
