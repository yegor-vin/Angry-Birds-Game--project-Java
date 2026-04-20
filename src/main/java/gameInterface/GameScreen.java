package gameInterface;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.SVGPath;
import javafx.scene.paint.Color;
import gameEngine.Game;



/**
 * Represents the main in-game UI overlay displayed during gameplay.
 *
 * This class is responsible for rendering and managing user interface elements
 * such as the pause button, score display, and pause menu overlay.
 * It interacts with the {@link Game} instance to control game state (pause/resume)
 * and reflect score updates.
 *
 * The layout dynamically adjusts to the size of the parent container using
 * property bindings.
 */
public class GameScreen extends Pane {
    /** Overlay displayed when the game is paused */
    private PauseOverlay pauseMenu;
    /** Label displayed the current score */
    private Label scoreLabel;


    /**
     * Class constructor that constructs the UI components such as:
     *
     *  - Pause button with svg icon
     *  - Score Label that positioned dynamically
     *  - Pause menu overlay
     *
     *   Also binds layout properties and sets up event handlers.
     *   @param game the main game instance used to control game state
     * */
    public GameScreen(Game game) {
        setPickOnBounds(false);

        Button pauseButton = new Button();
        SVGPath svgIconPause = new SVGPath();

        svgIconPause.setContent("M5.5 3.5A1.5 1.5 0 0 1 7 5v6a1.5 1.5 0 0 1-3 0V5a1.5 1.5 0 0 1 1.5-1.5m5 0A1.5 1.5 0 0 1 12 5v6a1.5 1.5 0 0 1-3 0V5a1.5 1.5 0 0 1 1.5-1.5");
        svgIconPause.setFill(Color.WHITE);
        svgIconPause.setScaleX(3);
        svgIconPause.setScaleY(3);
        pauseButton.setGraphic(svgIconPause);

        pauseButton.getStyleClass().addAll("button", "button--round");
        pauseButton.setLayoutX(10);
        pauseButton.setLayoutY(10);

        scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle("-fx-text-fill: white; -fx-font-size: 35; -fx-font-weight: bold;");
        scoreLabel.setLayoutY(20);
        scoreLabel.layoutXProperty().bind(this.widthProperty().subtract(scoreLabel.widthProperty()).subtract(50));

        pauseMenu = new PauseOverlay(
                () -> resumeGame(),
                game
        );


        pauseMenu.prefWidthProperty().bind(this.widthProperty());
        pauseMenu.prefHeightProperty().bind(this.heightProperty());

        getChildren().addAll(pauseButton, scoreLabel, pauseMenu);

        pauseButton.setOnMouseClicked(e -> {
           pauseGame();
        });


        if (game.getCurrentLevel() != null) {
            game.getCurrentLevel().addScore(0);
        }
    }


    /**
     * Updates the displayed score.
     *
     * @param score the current score to be shown on the screen
     */
    public void updateScore(int score) {
        scoreLabel.setText("Score: " + score);
    }


    /**
     * Resumes to game by hiding pause overlay.
     */
    private void resumeGame() {
        pauseMenu.hide();
    }


    /**
     * Pauses the game by showing the pause overlay.
     */
    private void pauseGame() {
        pauseMenu.show();
    }

}
