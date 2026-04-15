package objects;

/*import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;*/
import objects.GameObject;
import levels.Level;



import abilityStrategy.AbilityStrategy;

public abstract class Bird extends GameObject {

    private Level currentLevel;
    private AbilityStrategy strategy;
    private double velocityX = 0;
    private double velocityY = 0;
    private boolean isLaunched = false;
    private boolean canBeLaunched = true;
    protected boolean abilityUsed = false;

    public Bird(double x, double y, double width, double height, double mass, Level level, AbilityStrategy strategy) {
        super(x, y, width, height, mass);
        this.strategy = strategy;
        this.currentLevel = level;
    }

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

    public void launch() {
        this.isLaunched = true;
    }
    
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

    public void cantBeLaunched() {
        this.canBeLaunched = false;
    }

    public AbilityStrategy getStrategy() {
        return this.strategy;
    }

    public void useAbility() {
        if (!getAbilityUse() && getStrategy() != null) {
            getStrategy().useAbility(this);
        }
    }

}
