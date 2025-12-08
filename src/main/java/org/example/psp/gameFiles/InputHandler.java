package org.example.psp.gameFiles;

import javafx.scene.input.KeyEvent;
import org.example.psp.ui.OverlayManager;

import java.util.function.Consumer;

public class InputHandler {

    private final GameController controller;
    private final OverlayManager overlayManager;
    private final Runnable restartCallback;
    private final Runnable updateUICallback;
    private final Consumer<Runnable> exitCallback;

    public InputHandler(GameController controller, OverlayManager overlayManager,
                        Runnable restartCallback, Runnable updateUICallback,
                        Consumer<Runnable> exitCallback) {
        this.controller = controller;
        this.overlayManager = overlayManager;
        this.restartCallback = restartCallback;
        this.updateUICallback = updateUICallback;
        this.exitCallback = exitCallback;
    }

    public javafx.event.EventHandler<KeyEvent> getKeyHandler() {
        return e -> {
            String message = switch (e.getCode()) {
                case W, UP -> controller.movePlayer(0, -1);
                case S, DOWN -> controller.movePlayer(0, 1);
                case A, LEFT -> controller.movePlayer(-1, 0);
                case D, RIGHT -> controller.movePlayer(1, 0);
                case F -> {
                    controller.toggleFog();
                    yield "Fog toggled";
                }
                case H -> {
                    if (controller.getPlayer().consumeItem("Health Potion")) {
                        controller.getPlayer().takeHealth(1);
                        yield "Used Health Potion";
                    } else yield "No Health Potion";
                }
                default -> "";
            };

            controller.updateVisibility();

            updateUICallback.run();

            if (controller.isGameOver()) {
                overlayManager.showOverlay(
                        "You are dead!",
                        "/images/game-over.png",
                        restartCallback,
                        () -> exitCallback.accept(() -> System.exit(0))
                );
            } else if (controller.isVictory()) {
                overlayManager.showOverlay(
                        "You WON!",
                        "/images/Victory-royale.png",
                        restartCallback,
                        () -> exitCallback.accept(() -> System.exit(0))
                );
            }
        };
    }
}

