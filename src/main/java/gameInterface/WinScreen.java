package gameInterface;

import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import gameEngine.Game;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import levels.Level5;

/**
 * Represents the "win" (victory) overlay displayed when the player wins a level.
 *
 * This screen appears on top of the current game view and blocks user interaction
 * with underlying elements. It provides options to either move to next level
 * or exit back to the menu.
 *
 * The layout consists of:
 *  A title indicating victory
 *  A label displaying the player's score
 *  A button to move to next level
 *  An exit button to leave the level
 *
 * If the current level is the last one (e.g., {@link Level5}), the option
 * to proceed to the next level is not shown.
 *
 * User interactions are handled via mouse click event handlers, which delegate
 * control to the {@link Game} instance.
 */
public class WinScreen extends StackPane {
    /** Label displaying the final score achieved by the player */
    private Label scoreLabel;


    /**
     * Constructs the win screen overlay.
     * <p>
     * Initializes UI components, applies styling, displays the current score,
     * and sets up event handlers for navigating to the next level or exiting
     * the current level. Mouse events are consumed to prevent interaction
     * with underlying UI elements.
     * </p>
     *
     * @param game the main game instance used to control level progression
     *             and navigation
     */
    public WinScreen(Game game) {
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7)");
        this.setVisible(true);

        this.setPrefSize(getWidth(), getHeight());
        this.setOnMouseClicked(Event::consume);

        Button nextLevelButton = new Button("");
        Button exitButton = new Button();
        SVGPath svgIconHome = new SVGPath();
        SVGPath svgIconPlay = new SVGPath();

        svgIconHome.setContent("M8.707 1.5a1 1 0 0 0-1.414 0L.646 8.146a.5.5 0 0 0 .708.708L2 8.207V13.5A1.5 1.5 0 0 0 3.5 15h9a1.5 1.5 0 0 0 1.5-1.5V8.207l.646.647a.5.5 0 0 0 .708-.708L13 5.793V2.5a.5.5 0 0 0-.5-.5h-1a.5.5 0 0 0-.5.5v1.293zM13 7.207V13.5a.5.5 0 0 1-.5.5h-9a.5.5 0 0 1-.5-.5V7.207l5-5z");
        svgIconHome.setScaleX(3);
        svgIconHome.setScaleY(3);
        svgIconHome.setFill(Color.WHITE);


        exitButton.setGraphic(svgIconHome);

        svgIconPlay.setContent("m11.596 8.697-6.363 3.692c-.54.313-1.233-.066-1.233-.697V4.308c0-.63.692-1.01 1.233-.696l6.363 3.692a.802.802 0 0 1 0 1.393");
        svgIconPlay.setScaleX(3);
        svgIconPlay.setScaleY(3);
        svgIconPlay.setFill(Color.WHITE);
        nextLevelButton.setGraphic(svgIconPlay);

        scoreLabel = new Label(game.getCurrentLevel().getScore() + " POINTS");
        scoreLabel.setStyle("-fx-text-fill: white; -fx-font-size: 40; -fx-font-weight: bold;");

        VBox menuBox = new VBox(20);
        HBox hbox = new HBox(30);
        hbox.setAlignment(Pos.CENTER);
        menuBox.setAlignment(Pos.CENTER);

        Label title = new Label("VICTORY!");
        title.setStyle("-fx-text-fill: white;" + "-fx-font-size: 50;" + "-fx-font-weight: bold;");

        nextLevelButton.getStyleClass().addAll("button", "button--pause");
        exitButton.getStyleClass().addAll("button", "button--pause");

        nextLevelButton.setOnMouseClicked(e -> {
            game.startNextLevel();
        });

        exitButton.setOnMouseClicked(e -> {
            game.exitLevel();
        });

        if (game.getCurrentLevel() instanceof Level5) {
            hbox.getChildren().addAll(exitButton);
        } else {

            hbox.getChildren().addAll(exitButton, nextLevelButton);
        }
        menuBox.getChildren().addAll(title,scoreLabel, hbox);
        getChildren().addAll(menuBox);
    }

}
