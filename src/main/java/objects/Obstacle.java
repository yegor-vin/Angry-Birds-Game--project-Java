package objects;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import objects.GameObject;

/**
 * Represents a destructible obstacle in the game.
 *
 * Obstacles are static game objects that can be damaged and destroyed.
 * Each obstacle has a type that determines its durability (health)
 * and visual appearance.
 *
 * Supported obstacle types include:
 *    - Glass – low durability
 *    - Wood – medium durability
 *    - Stone – high durability
 */
public class Obstacle extends GameObject {
    /** Current health of the obstacle */
    private double health;
    /** Type of the obstacle */
    private String type;

    /**
     * Constructs an obstacle with specified properties.
     *
     * The initial health is determined based on the obstacle type.
     *
     * @param x      x-coordinate
     * @param y      y-coordinate
     * @param width  width of the obstacle
     * @param height height of the obstacle
     * @param type   type of the obstacle (Glass, Wood, Stone)
     * @param mass   mass used for physics calculations
     */
    public Obstacle(double x, double y, double width, double height, String type, double mass) {
        super(x, y, width, height, mass);

        this.type = type;
        switch (type) {
            case "Glass":
                this.health = 30;
                break;
            case "Wood":
                this.health = 60 ;
                break;
            case "Stone":
                this.health = 130;
                break;
        }
    }

    public String getType() {
        return this.type;
    }

    /**
     * Applies damage to the obstacle.
     *
     * @param damage amount of damage to subtract from health
     */
    public void takeDamage(double damage) {
        this.health -= damage;
    }

    /**
     * Checks whether the obstacle is destroyed.
     *
     * @return true if health is less than or equal to zero
     */
    public boolean isDead() {
        return this.health <= 0;
    }

    /**
     * Renders the obstacle based on its type.
     * <p>
     * Each type is drawn with a distinct color to visually differentiate
     * material properties.
     * </p>
     *
     * @param g the graphics context used for drawing
     */
    @Override
    public void draw(GraphicsContext g) {
        switch (getType()) {
            case "Glass":
                g.setFill(Color.LIGHTBLUE);
                break;
            case "Wood":
                g.setFill(Color.DARKORANGE);
                break;
            case "Stone":
                g.setFill(Color.GREY);
                break;
        }
        

        g.fillRect(getX(), getY(), getWidth(), getHeight());
        

        g.setStroke(Color.BLACK);
        g.setLineWidth(0.5);
        g.strokeRect(getX(), getY(), getWidth(), getHeight());
    }
}
