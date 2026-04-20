package gameInterface;

import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import gameEngine.Game;
import levels.Level;


/**
 * Represents a pause overlay displayed during gameplay.
 *
 * This overlay appears on top of the game screen when the game is paused,
 * blocking interaction with underlying elements. It provides options to
 * resume the game or exit the current level.
 *
 * The overlay uses a semi-transparent background and contains a centered
 * layout with a title and control buttons.
 */
public class PauseOverlay extends StackPane {


    /**
     * Constructs the pause overlay.
     *
     * Initializes UI components, applies styling, and sets up event handlers
     * for resuming the game or exiting the level. Mouse events are consumed
     * to prevent interaction with underlying UI elements.
     *
     * @param resume a {@link Runnable} action executed when the user chooses
     *               to resume the game
     * @param game   the main game instance used to exit the current level
     */
    public PauseOverlay(Runnable resume, Game game) {
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7)");
        this.setVisible(false);

        this.setPrefSize(getWidth(), getHeight());
        this.setOnMouseClicked(Event::consume);

        Button resumeButton = new Button("RESUME");
        Button exitButton = new Button("EXIT");

        VBox menuBox = new VBox(20);
        menuBox.setAlignment(Pos.CENTER);

        Label title = new Label("GAME PAUSED");
        title.setStyle("-fx-text-fill: white;" + "-fx-font-size: 50;" + "-fx-font-weight: bold;");

        resumeButton.getStyleClass().addAll("button", "button--pause");
        exitButton.getStyleClass().addAll("button", "button--pause");

        resumeButton.setOnMouseClicked(e -> {
            resume.run();
        });

        exitButton.setOnMouseClicked(e -> {
            hide();

            game.exitLevel();
        });

        menuBox.getChildren().addAll(title, resumeButton, exitButton);
        getChildren().addAll(menuBox);

    }
    /**
     * Displays the pause overlay and brings it to the front.
     */
    public void show() {
        this.setVisible(true);
        this.toFront();
    }
    /**
     * Hides the pause overlay .
     */
    public void hide() {
        this.setVisible(false);
    }
}
