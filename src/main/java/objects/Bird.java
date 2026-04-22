package objects;


import levels.Level;


import abilityStrategy.AbilityStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract base class representing a bird in the game.
 * <p>
 * A bird is a dynamic game object that can be launched, move under
 * physics simulation, and optionally use a special ability defined
 * by a strategy.
 * <p>
 * This class encapsulates common behavior such as velocity handling, birds coordinates,
 * launch state, and ability usage, while concrete bird types define
 * specific visuals and behaviors.
 * <p>
 * The class utilizes the Strategy design pattern via {@link AbilityStrategy}
 * to allow different birds to have unique abilities.
 */
public abstract class Bird extends GameObject {
    /**
     * Reference to the level the bird belongs to
     */
    private Level currentLevel;
    /**
     * Strategy defining the bird's special ability
     */
    private AbilityStrategy strategy;
    /**
     * horizontal velocity of the bird
     */
    private double velocityX = 0;
    /**
     * vertical velocity of the bird
     */
    private double velocityY = 0;
    /**
     * Indicates whether the bird has been launched
     */
    private boolean isLaunched = false;
    /**
     * Indicates whether the bird is allowed to be launched
     */
    private boolean canBeLaunched = true;
    /**
     * Indicates whether the bird's ability has been used
     */
    protected boolean abilityUsed = false;
    /**
     * Event logger for logging events
     */
    private Logger logger = LoggerFactory.getLogger(Slingshot.class);


    /**
     * Constructs a bird with a specific ability strategy.
     *
     * @param x        initial x-coordinate
     * @param y        initial y-coordinate
     * @param width    width of the bird
     * @param height   height of the bird
     * @param mass     mass used in physics calculations
     * @param level    the level the bird belongs to
     * @param strategy the ability strategy assigned to the bird
     */
    public Bird(double x, double y, double width, double height, double mass, Level level, AbilityStrategy strategy) {
        super(x, y, width, height, mass);
        this.strategy = strategy;
        this.currentLevel = level;
    }


    /**
     * Constructs a bird without a special ability.
     *
     * @param x      initial x-coordinate
     * @param y      initial y-coordinate
     * @param width  width of the bird
     * @param height height of the bird
     * @param mass   mass used in physics calculations
     * @param level  the level the bird belongs to
     */

    public Bird(double x, double y, double width, double height, double mass, Level level) {
        this(x, y, width, height, mass, level, null);
    }


    public double getVelocityX() {
        return this.velocityX;
    }

    public double getVelocityY() {
        return this.velocityY;
    }


    public boolean getIsLaunched() {
        return this.isLaunched;
    }

    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }

    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }

    /**
     * Marks the bird as launched.
     */
    public void launch() {
        this.isLaunched = true;
    }

    /**
     * @return true if the bird can be launched
     */
    public boolean canBeLaunched() {
        return canBeLaunched;
    }

    public void setCanBeLaunched(boolean canBeLaunched) {
        this.canBeLaunched = canBeLaunched;
    }

    public boolean getAbilityUse() {
        return this.abilityUsed;
    }

    public void setAbilityUse() {
        this.abilityUsed = true;
    }

    public Level getCurrentLevel() {
        return this.currentLevel;
    }

    public AbilityStrategy getStrategy() {
        return this.strategy;
    }

    /**
     * Executes the bird's special ability.
     * <p>
     * The ability can only be used once and only if a strategy is assigned.
     */
    public void useAbility() {
        if (!getAbilityUse() && getStrategy() != null) {
            getStrategy().useAbility(this);
            logger.debug("Ability used");

        }
    }

}
