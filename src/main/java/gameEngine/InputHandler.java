package gameEngine;

import javafx.scene.input.MouseEvent;
import javafx.scene.canvas.Canvas;
import objects.Bird;

/**
 * Handles user input (mouse events) for the game.
 *
 * This class connects mouse interactions on the canvas
 * with the game logic such as launching birds or activating abilities.
 */

public class InputHandler {
    /** Reference to the main game class instance */
    private Game game;

    /**
     * Creates an input handler and binds mouse events to the canvas.
     *
     * @param canvas the canvas on which mouse events are detected
     * @param game reference to the main game object
     */

    public InputHandler(Canvas canvas, Game game) {
        this.game = game;

        canvas.setOnMousePressed(this::mousePressed);
        canvas.setOnMouseDragged(this::mouseDragged);
        canvas.setOnMouseReleased(this::mouseReleased);
    }


    /**
     * Handles mouse press events.
     *
     * If a bird is already launched, triggers its special ability.
     * Otherwise, delegates the event to the game (slingshot interaction).
     *
     * @param e mouse event containing cursor position
     */
    private void mousePressed(MouseEvent e) {
        Bird currentBird = game.getCurrentBird();

        if (currentBird != null && currentBird.getIsLaunched()) {
            currentBird.useAbility();
        } else {
            game.onMousePressed(e.getX(), e.getY());
        }

    }
    /**
     * Handles mouse drag events.
     * Used for pulling the slingshot.
     *
     * @param e mouse event containing cursor position
     */
    private void mouseDragged(MouseEvent e) {
        game.onMouseDragged(e.getX(), e.getY());
    }

    /**
     * Handles mouse release events.
     * Used for releasing the slingshot and launching the bird.
     *
     * @param e mouse event containing cursor position
     */
    private void mouseReleased(MouseEvent e) {
        game.onMouseReleased(e.getX(), e.getY());
    }

}
