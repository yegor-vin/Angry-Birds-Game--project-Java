package objects;


import javafx.scene.canvas.GraphicsContext;


/**
 * Abstract base class representing a generic object in the game world.
 * <p>
 * A game object defines common physical properties such as position,
 * size, and mass. It also provides basic functionality like intersection
 * detection and rendering.
 * <p>
 * All interactive entities in the game (e.g., birds, pigs, obstacles)
 * extend this class and implement their own rendering logic.
 */
public abstract class GameObject {
    /**
     * X-coordinate of the object
     */
    private double x;
    /**
     * Y-coordinate of the object
     */
    private double y;
    /**
     * Width of the object
     */
    private double width;
    /**
     * Height of the object
     */
    private double height;
    /**
     * Mass of the object
     */
    private double mass;

    /**
     * Constructs a game object with specified position, size, and mass.
     *
     * @param x      initial x-coordinate
     * @param y      initial y-coordinate
     * @param width  width of the object
     * @param height height of the object
     * @param mass   mass of the object
     */
    public GameObject(double x, double y, double width, double height, double mass) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.mass = mass;
    }
    /**
     * Constructs a game object with specified position, size, without mass.
     *
     * @param x      initial x-coordinate
     * @param y      initial y-coordinate
     * @param width  width of the object
     * @param height height of the object
     */
    public GameObject(double x, double y, double width, double height) {
        this(x, y, width, height, 0);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getWidth() {
        return this.width;
    }

    public double getMass() {
        return mass;
    }

    public double getHeight() {
        return this.height;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }


    /**
     * Abstract method that renders the object.
     * <p>
     * Must be implemented by subclasses to define how the object
     * is drawn on the screen.
     *
     * @param g the graphics context used for drawing
     */
    public abstract void draw(GraphicsContext g);

    /**
     * Checks whether this object intersects with another object by comparing their bounding boxes.
     * <p>
     * Uses axis-aligned bounding box collision detection.
     *
     * @param other the other game object
     * @return true if the objects overlap, false otherwise
     */
    public boolean intersects(GameObject other) {
        return x < other.x + other.width &&
                x + width > other.x &&
                y < other.y + other.height &&
                y + height > other.y;
    }


}
