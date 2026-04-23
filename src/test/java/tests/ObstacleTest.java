package tests;

import objects.Obstacle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObstacleTest {

    @Test
    void testInitialHealthGlass() {
        Obstacle obstacle = new Obstacle(0, 0, 10, 10, "Glass", 1.0);
        assertEquals("Glass", obstacle.getType());
        assertFalse(obstacle.isDead());
        

        obstacle.takeDamage(29);
        assertFalse(obstacle.isDead());
        obstacle.takeDamage(1);
        assertTrue(obstacle.isDead());
    }

    @Test
    void testInitialHealthWood() {
        Obstacle obstacle = new Obstacle(0, 0, 10, 10, "Wood", 1.0);
        assertEquals("Wood", obstacle.getType());
        assertFalse(obstacle.isDead());

        obstacle.takeDamage(59);
        assertFalse(obstacle.isDead());
        obstacle.takeDamage(1);
        assertTrue(obstacle.isDead());
    }

    @Test
    void testInitialHealthStone() {
        Obstacle obstacle = new Obstacle(0, 0, 10, 10, "Stone", 1.0);
        assertEquals("Stone", obstacle.getType());
        assertFalse(obstacle.isDead());

        obstacle.takeDamage(129);
        assertFalse(obstacle.isDead());
        obstacle.takeDamage(1);
        assertTrue(obstacle.isDead());
    }

    @Test
    void testTakeDamage() {
        Obstacle obstacle = new Obstacle(0, 0, 10, 10, "Wood", 1.0);
        obstacle.takeDamage(20);
        assertFalse(obstacle.isDead());
        
        obstacle.takeDamage(40);
        assertTrue(obstacle.isDead());
    }

    @Test
    void testOverDamage() {
        Obstacle obstacle = new Obstacle(0, 0, 10, 10, "Glass", 1.0);
        obstacle.takeDamage(100);
        assertTrue(obstacle.isDead());
    }
}
