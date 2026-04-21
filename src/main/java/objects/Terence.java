package objects;


import abilityStrategy.AbilityStrategy;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import levels.Level;


/**
 * Concrete implementation of a {@link Bird} representing a terence bird.
 *
 * The terence bird is a basic bird type with no special ability.
 * It serves as a standard projectile in the game, but comparing to red bird, it has significantly increased mass,
 * so it can easily break stone obstacles.
 *
 * Unlike other bird types, this class does not utilize an
 * {@link AbilityStrategy}, making its behavior purely physics-based.
 */
public class Terence extends Bird {
    /** Image used to render the red bird */
    private Image image;

    /**
     * Constructs a terence bird with the specified properties.
     *
     * @param x      initial x-coordinate
     * @param y      initial y-coordinate
     * @param width  width of the bird
     * @param height height of the bird
     * @param mass   mass used in physics calculations
     * @param level  the level the bird belongs to
     */
    public Terence(double x, double y, double width, double height, double mass, Level level) {
        super(x, y, width, height, mass, level);
        image = new Image(getClass().getResourceAsStream("/images/terence.png"));

    }

    /**
     * Renders the red bird on the screen.
     *
     * @param g the graphics context used for drawing
     */
    @Override
    public void draw(GraphicsContext g) {
        g.drawImage(image, getX(), getY(), getWidth(), getHeight());
    }

}


