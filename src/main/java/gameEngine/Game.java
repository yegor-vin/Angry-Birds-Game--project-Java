package gameEngine;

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


public class Game extends Application {

    private Level currentLevel;
    private GraphicsContext gc;
    private Canvas canvas;
    private Bird currentBird;
    private PhysicsEngine physicsEngine;
    private InputHandler inputHandler;
    private Slingshot slingshot;
    private StackPane root;
    private Pane currentScreen;
    private PauseTransition pause;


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


    public void setScreen(Pane screen) {

        if (currentScreen != null) {
            root.getChildren().remove(currentScreen);
        }
        currentScreen = screen;

        screen.prefWidthProperty().bind(root.widthProperty());
        screen.prefHeightProperty().bind(root.heightProperty());

        root.getChildren().add(screen);

    }

    public void selectMenuScreen() {
        setScreen(new MenuScreen(this));


    }

    public void selectLevelScreen() {

        setScreen(new LevelScreen(this));


    }

    public void levelScreen() {
        setScreen(new GameScreen(this));

    }

    public void setLevel1() {
        this.currentLevel = new Level1(3, 2, 12);
        currentLevel.setSlingshot(slingshot);
        currentLevel.initLevel();
        currentBird = currentLevel.nextBird();
        slingshot.setBird(currentBird);

        levelScreen();
    }

    public void setLevel2() {
        this.currentLevel = new Level2(3, 3, 9);
        currentLevel.setSlingshot(slingshot);
        currentLevel.initLevel();
        currentBird = currentLevel.nextBird();
        slingshot.setBird(currentBird);

        levelScreen();
    }

    public void setLevel3() {
        this.currentLevel = new Level3(4, 4, 15);
        currentLevel.setSlingshot(slingshot);
        currentLevel.initLevel();
        currentBird = currentLevel.nextBird();
        slingshot.setBird(currentBird);

        levelScreen();
    }

    public void setLevel4() {
        this.currentLevel = new Level4(3, 3, 8);
        currentLevel.setSlingshot(slingshot);
        currentLevel.initLevel();
        currentBird = currentLevel.nextBird();
        slingshot.setBird(currentBird);

        levelScreen();
    }

    public void setLevel5() {
        this.currentLevel = new Level5(4, 4, 16);
        currentLevel.setSlingshot(slingshot);
        currentLevel.initLevel();
        currentBird = currentLevel.nextBird();
        slingshot.setBird(currentBird);

        levelScreen();
    }


    private void render() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        if (this.currentLevel != null) {
            currentLevel.drawObject(gc);
        }

    }

    public void exitLevel() {
        currentLevel.resetLevel();
        currentLevel = null;
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        selectLevelScreen();
    }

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

    public void onMousePressed(double x, double y) {
        slingshot.onMousePressed(x, y);

    }

    public void onMouseDragged(double x, double y) {
        slingshot.onMouseDragged(x, y);
    }

    public void onMouseReleased(double x, double y) {
        slingshot.onMouseReleased();
    }

    public Bird getCurrentBird() {
        return currentBird;
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    public void setWinScreen() {
        setScreen(new WinScreen(this));

    }

    public void setLoseScreen() {
        setScreen(new LoseScreen(this));
    }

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
