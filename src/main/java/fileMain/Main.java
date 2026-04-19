package fileMain;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.application.Application;
import gameEngine.Game;


/**
 * Main class that starts the game application.
 * */
public class Main {

    /**
     * Launches the JavaFX application.
     *
     * This method initializes and starts the {@link Game} class using the JavaFX
     * application lifecycle.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        Application.launch(Game.class, args);
    }
}



