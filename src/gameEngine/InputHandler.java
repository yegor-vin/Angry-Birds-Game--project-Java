package gameEngine;

import javafx.scene.input.MouseEvent;
import javafx.scene.canvas.Canvas;
import objects.Bird;

public class InputHandler {

    private Game game;

    public InputHandler(Canvas canvas, Game game) {
        this.game = game;

        canvas.setOnMousePressed(this::mousePressed);
        canvas.setOnMouseDragged(this::mouseDragged);
        canvas.setOnMouseReleased(this::mouseReleased);
    }

    private void mousePressed(MouseEvent e) {
        Bird currentBird = game.getCurrentBird();

        if (currentBird != null && currentBird.getIsLaunched()) {
            currentBird.useAbility();
        } else {

            game.onMousePressed(e.getX(), e.getY());
        }


    }

    private void mouseDragged(MouseEvent e) {
        game.onMouseDragged(e.getX(), e.getY());
    }

    private void mouseReleased(MouseEvent e) {
        game.onMouseReleased(e.getX(), e.getY());
    }



}
