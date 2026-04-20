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
 * Represents the "lose" (defeat) overlay displayed when the player fails a level.
 *
 * This screen appears on top of the current game view and blocks user interaction
 * with underlying elements. It provides options to either restart the level
 * or exit back to the menu.
 *
 * The layout consists of:
 *  A title indicating defeat
 *  A restart button to replay the current level
 *  >An exit button to leave the level
 *
 * User interactions are handled via mouse click event handlers, which delegate
 * control to the {@link Game} instance.
 */
public class LoseScreen extends StackPane {

    /**
     * Constructs the lose screen overlay.
     * <p>
     * Initializes UI components, applies styling, and sets up event handlers
     * for restarting or exiting the level. The overlay consumes mouse events
     * to prevent interaction with underlying UI elements.
     * </p>
     *
     * @param game the main game instance used to control level flow
     */
    public LoseScreen(Game game) {
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7)");
        this.setVisible(true);

        this.setPrefSize(getWidth(), getHeight());
        this.setOnMouseClicked(Event::consume);

        Button restartButton = new Button("");
        Button exitButton = new Button();
        SVGPath svgIconHome = new SVGPath();
        SVGPath svgIconRerun = new SVGPath();

        svgIconHome.setContent("M8.707 1.5a1 1 0 0 0-1.414 0L.646 8.146a.5.5 0 0 0 .708.708L2 8.207V13.5A1.5 1.5 0 0 0 3.5 15h9a1.5 1.5 0 0 0 1.5-1.5V8.207l.646.647a.5.5 0 0 0 .708-.708L13 5.793V2.5a.5.5 0 0 0-.5-.5h-1a.5.5 0 0 0-.5.5v1.293zM13 7.207V13.5a.5.5 0 0 1-.5.5h-9a.5.5 0 0 1-.5-.5V7.207l5-5z");
        svgIconHome.setScaleX(3);
        svgIconHome.setScaleY(3);
        svgIconHome.setFill(Color.WHITE);


        exitButton.setGraphic(svgIconHome);

        String rerunPath = """
                 M8 3a5 5 0 1 0 4.546 2.914.5.5 0 0 1 .908-.417A6 6 0 1 1 8 2z
                """ + """
                M8 4.466V.534a.25.25 0 0 1 .41-.192l2.36 1.966c.12.1.12.284 0 .384L8.41 4.658A.25.25 0 0 1 8 4.466
                """;

        svgIconRerun.setContent(rerunPath);
        svgIconRerun.setScaleX(3);
        svgIconRerun.setScaleY(3);
        svgIconRerun.setFill(Color.WHITE);
        restartButton.setGraphic(svgIconRerun);

        VBox menuBox = new VBox(20);
        HBox hbox = new HBox(30);
        hbox.setAlignment(Pos.CENTER);
        menuBox.setAlignment(Pos.CENTER);

        Label title = new Label("DEFEAT");
        title.setStyle("-fx-text-fill: white;" + "-fx-font-size: 50;" + "-fx-font-weight: bold;");

        restartButton.getStyleClass().addAll("button", "button--pause");
        exitButton.getStyleClass().addAll("button", "button--pause");

        restartButton.setOnMouseClicked(e -> {
            game.restartLevel();
        });

        exitButton.setOnMouseClicked(e -> {
            game.exitLevel();
        });


        hbox.getChildren().addAll(exitButton, restartButton);
        menuBox.getChildren().addAll(title, hbox);
        getChildren().addAll(menuBox);
    }


}
