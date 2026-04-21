package objects;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import objects.GameObject;
import javafx.scene.image.Image;


/**
 * Represents a pig (target) in the game.
 *
 * Pigs are destructible game objects that the player must eliminate
 * to complete a level. Each pig has a health value and is removed
 * when its health reaches zero.
 *
 * There are two types of pigs:
 * - Standard pig
 * - King pig (visually distinct, appears on level 5)
 *
 * The type affects only the visual representation, not the behavior.
 */
public class Pig extends GameObject {
    /** Current health of the pig */
    private double health = 150;
    /** Image used for rendering pigs */
    private Image image;
    /** Defines if the pig is king or not */
    private boolean isKing;


    /**
     * Constructs a pig with specified properties.
     *
     * @param x       x-coordinate
     * @param y       y-coordinate
     * @param width   width of the pig
     * @param height  height of the pig
     * @param mass    mass used for physics calculations
     * @param isKing  true if this is a king pig, false otherwise
     */
    public Pig(double x, double y, double width, double height, double mass, boolean isKing) {
        super(x, y, width, height, mass);
        this.isKing = isKing;
        if (isKing) {
            image = new Image(getClass().getResourceAsStream("/images/kingPig.png"));
        } else {
            image = new Image(getClass().getResourceAsStream("/images/pig.png"));
        }
    }

    /**
     * Applies damage to the pig.
     *
     * @param damage amount of damage to subtract from health
     */
    public void takeDamage(double damage) {
        this.health -= damage;
    }

    /**
     * Checks whether the pig is destroyed.
     *
     * @return true if health is less than or equal to zero
     */
    public boolean isDead() {
        return this.health <= 0;
    }

    /**
     * Renders the pig on the screen.
     *
     * @param g the graphics context used for drawing
     */
    @Override
    public void draw(GraphicsContext g) {
        g.drawImage(image, getX(), getY(), getWidth(), getHeight());

    }
}

