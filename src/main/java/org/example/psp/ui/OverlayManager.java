package org.example.psp.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class OverlayManager {

    private final StackPane rootPane;
    private VBox currentOverlay;

    public OverlayManager(StackPane rootPane) {
        this.rootPane = rootPane;
    }

    public void showOverlay(String text, String imagePath, Runnable onRestart, Runnable onExit) {
        removeOverlay();

        currentOverlay = new VBox(40);
        currentOverlay.setAlignment(Pos.CENTER);
        currentOverlay.setStyle("-fx-background-color: rgba(0,0,0,0.8);");
        currentOverlay.prefWidthProperty().bind(rootPane.widthProperty());
        currentOverlay.prefHeightProperty().bind(rootPane.heightProperty());

        ImageView img = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        img.setFitWidth(300);
        img.setFitHeight(200);
        img.setPreserveRatio(true);

        Label label = new Label(text);
        label.setStyle("-fx-text-fill: red; -fx-font-size: 28px; -fx-font-weight: bold;");

        Button restartBtn = new Button("Restart");
        restartBtn.setOnAction(e -> {
            onRestart.run();
            removeOverlay();
        });

        Button exitBtn = new Button("Exit");
        exitBtn.setOnAction(e -> onExit.run());

        currentOverlay.getChildren().addAll(img, label, restartBtn, exitBtn);
        rootPane.getChildren().add(currentOverlay);
    }

    public void removeOverlay() {
        if (currentOverlay != null) {
            rootPane.getChildren().remove(currentOverlay);
            currentOverlay = null;
        }
    }
}
