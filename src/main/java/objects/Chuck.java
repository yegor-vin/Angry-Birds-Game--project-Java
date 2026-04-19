package objects;


import abilityStrategy.AbilityStrategy;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import levels.Level;




public class Chuck extends Bird {
    private Image image;

    public Chuck(double x, double y, double width, double height, double mass,  AbilityStrategy strategy, Level level) {
        super(x, y, width, height, mass, level, strategy);
        image = new Image(getClass().getResourceAsStream("/images/chuck.png"));

    }

    @Override
    public void draw(GraphicsContext g) {
        g.drawImage(image, getX(), getY(), getWidth(), getHeight());
    }
}
