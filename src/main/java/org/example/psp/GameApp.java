package org.example.psp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.psp.gameFiles.GameController;
import org.example.psp.gameFiles.InputHandler;
import org.example.psp.ui.*;

public class GameApp extends Application {

    private GameController controller;
    private UIUpdater uiUpdater;
    private UIBuilder uiBuilder;
    private Scene scene;

    private static final int GRID_SIZE = 10;
    private static final int WINDOW_SIZE = 720;

    @Override
    public void start(Stage stage) {
        controller = new GameController(GRID_SIZE, GRID_SIZE);

        uiBuilder = new UIBuilder(controller, WINDOW_SIZE);
        uiBuilder.build(stage);

        uiUpdater = new UIUpdater(
                uiBuilder.getMapRenderer(),
                uiBuilder.getInventoryPanel(),
                uiBuilder.getStatsPanel()
        );

        InputHandler inputHandler = new InputHandler(
                controller,
                uiBuilder.getOverlayManager(),
                this::handleRestart,
                () -> uiUpdater.update(controller),
                Runnable::run
        );

        scene = uiBuilder.getScene();
        scene.setOnKeyPressed(inputHandler.getKeyHandler());

        uiUpdater.update(controller);
    }

    private void handleRestart() {
        controller.restartGame();

        uiBuilder.getInventoryPanel().setPlayer(controller.getPlayer());
        uiBuilder.getStatsPanel().setPlayer(controller.getPlayer());

        uiUpdater.update(controller);
        uiBuilder.getOverlayManager().removeOverlay();
    }
}
