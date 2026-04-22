package objects;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Represents a slingshot used to launch birds in the game.
 * <p>
 * The slingshot allows the player to drag a loaded bird within a limited range
 * and release it to launch with a velocity proportional to the drag distance.
 * <p>
 * It also provides a visual trajectory preview while dragging, based on
 * projectile motion equations.
 */
public class Slingshot {
    /**
     * Center X-coordinate of the slingshot
     */
    private double centerX;
    /**
     * Center Y-coordinate of the slingshot
     */
    private double centerY;
    /**
     * Maximum distance that bird can be dragged
     */
    private double maxDistance;
    /**
     * Multiplier controlling launch velocity (power)
     */
    private double power = 8.0;
    /**
     * Indicates whether the bird is currently being dragged
     */
    private boolean isDragged = false;
    /**
     * Image used to render the slingshot
     */
    private Image image;
    /**
     * Width of the slingshot
     */
    private double width;
    /**
     * Height of the slingshot
     */
    private double height;
    /**
     * Vertical offset of the elastic band
     */
    private double bandOffsetY = 170.0;
    /**
     * Horizontal offset of the elastic band
     */
    private double bandOffsetX = 30.0;
    /**
     * Resting X position of the loaded bird
     */
    private double restX;
    /**
     * Resting Y position of the loaded bird
     */
    private double restY;
    /**
     * Current dragged X position
     */
    private double currentX;
    /**
     * Current dragged Y position
     */
    private double currentY;
    /**
     * Current loaded bird
     */
    private Bird loadedBird;
    /**
     * Event logger for logging events
     */
    private Logger logger = LoggerFactory.getLogger(Slingshot.class);


    /**
     * Constructs a slingshot at a given position and size, sets maxDistance and Image values.
     *
     * @param x      center x-coordinate
     * @param y      center y-coordinate
     * @param width  width of the slingshot
     * @param height height of the slingshot
     */
    public Slingshot(double x, double y, double width, double height) {
        this.centerX = x;
        this.centerY = y;
        this.width = width;
        this.height = height;
        this.maxDistance = width;

        image = new Image(getClass().getResourceAsStream("/images/slingshot.png"));
    }

    /**
     * Loads a bird into the slingshot and positions it at the resting point.
     *
     * @param bird the bird to be loaded
     */
    public void setBird(Bird bird) {
        this.loadedBird = bird;
        restX = this.centerX - this.bandOffsetX;
        restY = this.centerY - this.bandOffsetY;
        if (loadedBird != null) {
            bird.setX(restX);
            bird.setY(restY);

        }
    }

    /**
     * Handles mouse press events to initiate dragging, if user presses on screen on distance more than 100px from slingshot,
     * it doesn't activate the slingshot.
     *
     * @param x x-coordinate of the mouse
     * @param y y-coordinate of the mouse
     */
    public void onMousePressed(double x, double y) {
        if (loadedBird == null) return;


        double hitRadius = 100;
        double dx = x - restX;
        double dy = y - restY;
        if (Math.sqrt(dx * dx + dy * dy) < hitRadius) {
            isDragged = true;
            this.currentX = x;
            this.currentY = y;
        }

    }

    /**
     * Handles mouse drag events to update the bird's position.
     * The drag distance is clamped to a maximum radius.
     *
     * @param x current mouse x-coordinate
     * @param y current mouse y-coordinate
     */
    public void onMouseDragged(double x, double y) {
        if (!isDragged || loadedBird == null) return;

        double dx = x - restX;
        double dy = y - restY;

        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > maxDistance) {
            double scale = maxDistance / distance;
            dx *= scale;
            dy *= scale;
        }

        currentX = dx + restX;
        currentY = dy + restY;

        loadedBird.setX(currentX);
        loadedBird.setY(currentY);
    }

    /**
     * Handles mouse release events and launches the bird.
     * <p>
     * The launch velocity is calculated based on the displacement
     * from the resting position and power of slingshot is applied.
     */
    public void onMouseReleased() {
        if (!isDragged || loadedBird == null) return;

        isDragged = false;

        double dx = restX - currentX;
        double dy = restY - currentY;

        double velocityX = dx * power;
        double velocityY = dy * power;

        loadedBird.setVelocityX(velocityX);
        loadedBird.setVelocityY(velocityY);
        loadedBird.launch();

        loadedBird = null;

        logger.debug("Bird launched");
    }

    /**
     * Renders the slingshot and, if applicable, the trajectory preview.
     *
     * @param g the graphics context used for drawing
     */
    public void draw(GraphicsContext g) {
        g.drawImage(image, centerX - width / 2,
                centerY - height, width, height);

        if (isDragged && loadedBird != null) {
            double simX = loadedBird.getX() + loadedBird.getWidth() / 2;
            double simY = loadedBird.getY() + loadedBird.getHeight() / 2;
            double simVX = (restX - currentX) * power;
            double simVY = (restY - currentY) * power;
            double gravity = 400;
            double tStep = 0.13;

            g.setFill(Color.WHITE);
            g.setGlobalAlpha(1.0);
            for (int i = 1; i < 7; i++) {
                double t = i * tStep;
                double nextX = simX + simVX * t;
                double nextY = simY + simVY * t + 0.5 * gravity * t * t;

                double dotSize = 8;

                g.fillOval(nextX - dotSize / 2, nextY - dotSize / 2, dotSize, dotSize);
            }


            g.setStroke(Color.rgb(48, 23, 8));
            g.setLineWidth(10);


            g.strokeLine(centerX - 20, centerY - height + 30, loadedBird.getX() + loadedBird.getWidth() / 2, loadedBird.getY() + loadedBird.getHeight() / 2);
            g.strokeLine(centerX + 20, centerY - height + 30, loadedBird.getX() + loadedBird.getWidth() / 2, loadedBird.getY() + loadedBird.getHeight() / 2);
        }
    }
}
