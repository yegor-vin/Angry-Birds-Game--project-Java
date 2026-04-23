package tests;

import Exceptions.IllegalLevelParameterException;
import abilityStrategy.ExplodeStrategy;
import abilityStrategy.SpeedStrategy;
import abilityStrategy.SplitStrategy;
import gameEngine.PhysicsEngine;
import javafx.application.Platform;
import levels.Level;
import levels.Level1;
import objects.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class AbilitiesTest {
    private Level1 level;
    private Bird bird;

    @Mock
    private Pig mockPigInRange;
    @Mock
    private Pig mockPigOutOfRange;
    @Mock
    private Obstacle mockObstacleInRange;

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
    void setUp() throws IllegalLevelParameterException {
        MockitoAnnotations.openMocks(this);
        level = new Level1(1, 3, 4);
    }

    @Test
    void testSplitAbility() {
        bird = new Blue(400, 500, 60, 60, 2, new SplitStrategy(), level);
        level.getBirds().add(bird);
        
        bird.useAbility();
        level.update(new PhysicsEngine());
        
        assertEquals(3, level.getBirds().size());
    }

    @Test
    void testSpeedAbility() {
        bird = new Chuck(100, 100, 60, 60, 2, new SpeedStrategy(), level);
        bird.setVelocityY(100);
        bird.setVelocityX(100);
        
        bird.useAbility();
        
        assertEquals(200, bird.getVelocityY());
        assertEquals(200, bird.getVelocityX());
    }

    @Test
    void testExplodeAbility() {

        ExplodeStrategy explodeStrategy = new ExplodeStrategy();
        bird = new Bomb(100, 100, 60, 60, 2, explodeStrategy, level);
        bird.setVelocityX(100);
        bird.setVelocityY(100);


        when(mockPigInRange.getX()).thenReturn(140.0);
        when(mockPigInRange.getY()).thenReturn(140.0);
        when(mockPigInRange.getWidth()).thenReturn(20.0);
        when(mockPigInRange.getHeight()).thenReturn(20.0);


        when(mockPigOutOfRange.getX()).thenReturn(500.0);
        when(mockPigOutOfRange.getY()).thenReturn(500.0);
        when(mockPigOutOfRange.getWidth()).thenReturn(20.0);
        when(mockPigOutOfRange.getHeight()).thenReturn(20.0);

        when(mockObstacleInRange.getX()).thenReturn(200.0);
        when(mockObstacleInRange.getY()).thenReturn(200.0);
        when(mockObstacleInRange.getWidth()).thenReturn(20.0);
        when(mockObstacleInRange.getHeight()).thenReturn(20.0);


        Level spyLevel = spy(level);
        doReturn(Arrays.asList(mockPigInRange, mockPigOutOfRange)).when(spyLevel).getPigs();
        doReturn(Arrays.asList(mockObstacleInRange)).when(spyLevel).getObstacles();
        
        Bird testBird = new Bomb(100, 100, 60, 60, 2, explodeStrategy, spyLevel);
        testBird.setVelocityX(100);
        testBird.setVelocityY(100);


        testBird.useAbility();


        verify(mockPigInRange).takeDamage(anyDouble());
        verify(mockPigOutOfRange, never()).takeDamage(anyDouble());
        verify(mockObstacleInRange).takeDamage(anyDouble());
        

        assertEquals(30.0, testBird.getVelocityX(), 0.01);
        assertEquals(30.0, testBird.getVelocityY(), 0.01);
        
        verify(spyLevel).addExplosion(eq(130.0), eq(130.0), eq(200.0));
        assertTrue(testBird.getAbilityUse());
    }
}
