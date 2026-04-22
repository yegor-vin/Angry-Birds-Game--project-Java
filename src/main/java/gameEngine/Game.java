package gameEngine;

import Exceptions.IllegalLevelParameterException;
import gameInterface.*;
import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import levels.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import objects.Bird;
import gameEngine.InputHandler;
import gameEngine.PhysicsEngine;
import objects.Slingshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main game class for the Angry Birds application.
 * <p>
 * This class is responsible for:
 * - Initializing the JavaFX application
 * - Managing scenes and screens (menu, levels, win/lose)
 * - Handling the game loop (update + render)
 * - Controlling level transitions and game state
 */

public class Game extends Application {
    /**
     * Current active level
     */
    private Level currentLevel;
    /**
     * Graphics content used for drawing
     */
    private GraphicsContext gc;
    /**
     * Canvas for reading game objects
     */
    private Canvas canvas;
    /**
     * Current active bird
     */
    private Bird currentBird;
    /**
     * Physics engine for handling movement and collisions
     */
    private PhysicsEngine physicsEngine;
    /**
     * Handles user input (mouse interactions)
     */
    private InputHandler inputHandler;
    /**
     * Slingshot used to launch birds
     */
    private Slingshot slingshot;
    /**
     * Root container for all UI elements
     */
    private StackPane root;
    /**
     * Currently displayed screen
     */
    private Pane currentScreen;
    /**
     * Provides pause before Victory and Defeat screens are set
     */
    private PauseTransition pause;
    /**
     * Event logger for logging events
     */
    private Logger logger;

    /**
     * Entry point for JavaFX application.
     * Initializes UI components, scene, and starts the game loop.
     *
     * @param stage primary application window
     */
    @Override
    public void start(Stage stage) {

        root = new StackPane();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        canvas = new Canvas();
        canvas.widthProperty().bind(root.widthProperty());
        canvas.heightProperty().bind(root.heightProperty());
        gc = canvas.getGraphicsContext2D();

        inputHandler = new InputHandler(canvas, this);
        slingshot = new Slingshot(430, 930, 100, 150);
        physicsEngine = new PhysicsEngine();
        pause = new PauseTransition(Duration.seconds(1));
        logger = LoggerFactory.getLogger(Game.class);
        logger.info("Game launched successfully!");


        stage.setTitle("Angry Birds");
        stage.setFullScreen(true);

        ImageView background = new ImageView(new Image(getClass().getResource("/images/background.jpg").toExternalForm()));

        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());
        background.setPreserveRatio(false);

        root.getChildren().add(background);
        root.getChildren().add(canvas);
        selectMenuScreen();
        stage.setScene(scene);
        stage.setFullScreen(true);

        stage.show();
        startGameLoop();
    }

    /**
     * Starts the main game loop using AnimationTimer.
     * Continuously updates and renders the game.
     */
    private void startGameLoop() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (currentLevel != null) {
                    update();
                    render();
                }
            }
        }.start();
    }

    /**
     * Sets the current visible screen.
     * Removes the previous screen and adds the new one.
     *
     * @param screen the new screen to display
     */
    public void setScreen(Pane screen) {

        if (currentScreen != null) {
            root.getChildren().remove(currentScreen);
        }
        currentScreen = screen;

        screen.prefWidthProperty().bind(root.widthProperty());
        screen.prefHeightProperty().bind(root.heightProperty());

        root.getChildren().add(screen);

    }

    /**
     * Displays the main menu screen
     */
    public void selectMenuScreen() {
        setScreen(new MenuScreen(this));
        logger.debug("Menu screen displayed");

    }

    /**
     * Displays the level selection screen
     */
    public void selectLevelScreen() {

        setScreen(new LevelScreen(this));
        logger.debug("Level selection screen displayed");

    }

    /**
     * Displays the game screen
     */
    public void levelScreen() {
        setScreen(new GameScreen(this));
    }

    /**
     * Initializes and starts Level 1 of the game.
     *
     * This method creates a new {@link Level1} instance with predefined parameters,
     * configures the slingshot, initializes game objects, and prepares the first bird
     * for launching. After setup, the game transitions to the level screen.
     *
     * If invalid parameters are provided during level creation, an
     * {@link IllegalLevelParameterException} is caught and logged.
     */
    public void setLevel1() {
        try {

            this.currentLevel = new Level1(3, 2, 12);
            currentLevel.setSlingshot(slingshot);
            currentLevel.initLevel();
            currentBird = currentLevel.nextBird();
            slingshot.setBird(currentBird);

            levelScreen();
            logger.info("Level 1 started and displayed");

        } catch (IllegalLevelParameterException e) {
            logger.error("Detected invalid parameters for level 1");
            e.printStackTrace();
        }
    }

    /**
     * Initializes and starts Level 2 of the game.
     *
     * This method creates a new {@link Level2} instance with predefined parameters,
     * configures the slingshot, initializes game objects, and prepares the first bird
     * for launching. After setup, the game transitions to the level screen.
     *
     * If invalid parameters are provided during level creation, an
     * {@link IllegalLevelParameterException} is caught and logged.
     */
    public void setLevel2() {
        try {

            this.currentLevel = new Level2(3, 3, 9);
            currentLevel.setSlingshot(slingshot);
            currentLevel.initLevel();
            currentBird = currentLevel.nextBird();
            slingshot.setBird(currentBird);

            levelScreen();
            logger.info("Level 2 started and displayed");

        } catch (IllegalLevelParameterException e) {
            logger.error("Detected invalid parameters for level 2");
            e.printStackTrace();
        }
    }

    /**
     * Initializes and starts Level 3 of the game.
     *
     * This method creates a new {@link Level3} instance with predefined parameters,
     * configures the slingshot, initializes game objects, and prepares the first bird
     * for launching. After setup, the game transitions to the level screen.
     *
     * If invalid parameters are provided during level creation, an
     * {@link IllegalLevelParameterException} is caught and logged.
     */
    public void setLevel3() {
        try {
            this.currentLevel = new Level3(4, 4, 15);
            currentLevel.setSlingshot(slingshot);
            currentLevel.initLevel();
            currentBird = currentLevel.nextBird();
            slingshot.setBird(currentBird);

            levelScreen();
            logger.info("Level 3 started and displayed");

        } catch (IllegalLevelParameterException e) {
            logger.error("Detected invalid parameters for level 3");
            e.printStackTrace();
        }
    }

    /**
     * Initializes and starts Level 4 of the game.
     *
     * This method creates a new {@link Level4} instance with predefined parameters,
     * configures the slingshot, initializes game objects, and prepares the first bird
     * for launching. After setup, the game transitions to the level screen.
     *
     * If invalid parameters are provided during level creation, an
     * {@link IllegalLevelParameterException} is caught and logged.
     */
    public void setLevel4() {
        try {

            this.currentLevel = new Level4(3, 3, 8);
            currentLevel.setSlingshot(slingshot);
            currentLevel.initLevel();
            currentBird = currentLevel.nextBird();
            slingshot.setBird(currentBird);

            levelScreen();
            logger.info("Level 4 started and displayed");

        } catch (IllegalLevelParameterException e) {
            logger.error("Detected invalid parameters for level 4");
            e.printStackTrace();
        }
    }

    /**
     * Initializes and starts Level 5 of the game.
     *
     * This method creates a new {@link Level5} instance with predefined parameters,
     * configures the slingshot, initializes game objects, and prepares the first bird
     * for launching. After setup, the game transitions to the level screen.
     *
     * If invalid parameters are provided during level creation, an
     * {@link IllegalLevelParameterException} is caught and logged.
     */
    public void setLevel5() {
        try {
            this.currentLevel = new Level5(4, 4, 16);
            currentLevel.setSlingshot(slingshot);
            currentLevel.initLevel();
            currentBird = currentLevel.nextBird();
            slingshot.setBird(currentBird);

            levelScreen();
            logger.info("Level 5 started and displayed");

        } catch (IllegalLevelParameterException e) {
            logger.error("Detected invalid parameters for level 5");
            e.printStackTrace();
        }
    }

    /**
     * Renders all game objects onto the canvas.
     */
    private void render() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (this.currentLevel != null) {
            currentLevel.drawObject(gc);
        }

    }

    /**
     * Exits the level, resets level and returning on level select screen.
     */
    public void exitLevel() {
        currentLevel.resetLevel();
        currentLevel = null;
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        selectLevelScreen();
        logger.info("Level exited");

    }

    /**
     * Updates game logic, including physics and win/lose conditions, setting next bird in slingshot if launched bird is stopped.
     */
    public void update() {
        currentLevel.update(physicsEngine);

        if (currentScreen instanceof GameScreen) {
            ((GameScreen) currentScreen).updateScore(currentLevel.getScore());
        }

        if (currentBird != null) {
            if (currentBird.getIsLaunched()) {

                boolean isStopped = Math.abs(currentBird.getVelocityX()) < 1.0 && Math.abs(currentBird.getVelocityY()) < 1.0;
                if (isStopped) {
                    if (currentLevel.checkWinCondition()) {

                        pause.setOnFinished(event -> {
                            setWinScreen();
                        });
                        ;
                        pause.play();
                    } else if (currentLevel.checkLoseCondition()) {
                        pause.setOnFinished(event -> {
                            setLoseScreen();
                        });
                        ;
                        pause.play();
                    }

                    currentBird = currentLevel.nextBird();
                    slingshot.setBird(currentBird);
                }
            }
        }
    }

    /**
     * Handles mouse press event on slingshot
     */
    public void onMousePressed(double x, double y) {
        slingshot.onMousePressed(x, y);

    }

    /**
     * Handles mouse drag event on slingshot.
     */
    public void onMouseDragged(double x, double y) {
        slingshot.onMouseDragged(x, y);
    }

    /**
     * Handles mouse release event on slingshot
     */
    public void onMouseReleased(double x, double y) {
        slingshot.onMouseReleased();
    }

    public Bird getCurrentBird() {
        return currentBird;
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Displays win screen.
     */
    public void setWinScreen() {
        setScreen(new WinScreen(this));
        logger.info("Level victory");


    }

    /**
     * Displays lose screen.
     */
    public void setLoseScreen() {
        setScreen(new LoseScreen(this));
        logger.info("Level defeat");
    }


    /**
     * Restarts the current level.
     */
    public void restartLevel() {
        currentLevel.resetLevel();

        if (currentLevel instanceof Level1) {
            setLevel1();
        } else if (currentLevel instanceof Level2) {
            setLevel2();
        } else if (currentLevel instanceof Level3) {
            setLevel3();
        } else if (currentLevel instanceof Level4) {
            setLevel4();
        } else if (currentLevel instanceof Level5) {
            setLevel5();
        }
    }

    /**
     * Starts next level based on current level.
     */
    public void startNextLevel() {
        if (currentLevel instanceof Level1) {
            setLevel2();
        } else if (currentLevel instanceof Level2) {
            setLevel3();
        } else if (currentLevel instanceof Level3) {
            setLevel4();
        } else if (currentLevel instanceof Level4) {
            setLevel5();
        }
    }

}
