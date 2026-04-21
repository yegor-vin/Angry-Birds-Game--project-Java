package objects;

import abilityStrategy.AbilityStrategy;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import levels.Level;

/**
 * Concrete implementation of a {@link Bomb} representing a bomb bird.
 *
 * This bird type is rendered using a specific image and can utilize
 * a special ability defined by an {@link AbilityStrategy}.
 *
 * The bomb bird is typically associated with ability such as exploding.
 */
public class Bomb extends Bird {
    /** Image used to render the bird */
    private Image image;

    /**
     * Constructs a bomb bird with the specified properties and ability, sets image value.
     *
     * @param x        initial x-coordinate
     * @param y        initial y-coordinate
     * @param width    width of the bird
     * @param height   height of the bird
     * @param mass     mass used in physics calculations
     * @param strategy ability strategy assigned to the bird
     * @param level    the level the bird belongs to
     */
    public Bomb(double x, double y, double width, double height, double mass, AbilityStrategy strategy, Level level) {
        super(x, y, width, height, mass, level, strategy);
        image = new Image(getClass().getResourceAsStream("/images/bomb.png"));

    }

    /**
     * Renders the blue bird on the screen.
     *
     * @param g the graphics context used for drawing
     */
    @Override
    public void draw(GraphicsContext g) {
        g.drawImage(image, getX(), getY(), getWidth(), getHeight());
    }
}
