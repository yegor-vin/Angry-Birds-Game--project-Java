package objects;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import levels.Level;

public class Terence extends Bird {
    private Image image;

    public Terence(double x, double y, double width, double height, double mass, Level level) {
        super(x, y, width, height, mass, level);
        image = new Image(getClass().getResourceAsStream("/images/terence.png"));

    }

    @Override
    public void draw(GraphicsContext g) {
        g.drawImage(image, getX(), getY(), getWidth(), getHeight());
    }

}


