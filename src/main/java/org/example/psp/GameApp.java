package org.example.psp;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.psp.gameFiles.*;
import org.example.psp.ui.MapRenderer;

public class GameApp extends Application {

    private GridPane gridPane;
    private Label infoLabel;
    private Label statsLabel;
    private VBox inventoryBox;
    private VBox overlay;
    private GameController controller;
    private MapRenderer mapRenderer;

    private static final int gridSize = 8;
    private static final int windowSize = 720;
    private static final int tileSize = windowSize / gridSize;

    @Override
    public void start(Stage stage) {
        gridPane = new GridPane();
        gridPane.setStyle("-fx-background-color: darkgreen;");

        controller = new GameController(gridSize, gridSize);
        mapRenderer = new MapRenderer(gridPane, tileSize);

        infoLabel = new Label("Welcome to Treasure Island!");
        infoLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label healthLabel = new Label();
        statsLabel = new Label();
        updateStatDisplay(healthLabel); // initialize with starting values

        VBox infoLayout = new VBox(10, healthLabel, statsLabel, infoLabel);
        infoLayout.setAlignment(Pos.CENTER);

        inventoryBox = new VBox(10);
        inventoryBox.setAlignment(Pos.TOP_RIGHT);
        inventoryBox.setStyle("-fx-background-color: rgba(255,255,255,0.3); -fx-padding: 40px; -fx-border-radius: 20px;");

        BorderPane uiLayout = new BorderPane();
        uiLayout.setCenter(gridPane);
        uiLayout.setBottom(infoLayout);

        StackPane root = new StackPane(uiLayout, inventoryBox);
        StackPane.setAlignment(inventoryBox, Pos.TOP_RIGHT);

        Scene scene = new Scene(root, 1400, 900);
        stage.setTitle("Treasure Island");
        stage.setScene(scene);
        stage.show();

        updateMap();
        updateInventory();
        
        scene.setOnKeyPressed(e -> {
            String message = "";
            switch (e.getCode()) {
                case W, UP -> message = controller.movePlayer(0, -1);
                case S, DOWN -> message = controller.movePlayer(0, 1);
                case A, LEFT -> message = controller.movePlayer(-1, 0);
                case D, RIGHT -> message = controller.movePlayer(1, 0);
                case F -> {
                    controller.toggleFog();
                    message = "Fog of War: " + (controller.isFogEnabled() ? "ON" : "OFF");
                }
                case H -> {
                    boolean used = controller.getPlayer().consumeItem("Health Potion");
                    if (used) {
                        controller.getPlayer().takeHealth(1); // heals 1
                        message = "You used a Health Potion! Health: " + controller.getPlayer().getHealth();
                    } else {
                        message = "No Health Potion in inventory!";
                    }
                    updateInventory();
                }
            }

            controller.updateVisibility();
            updateMap();
            updateInventory();

            infoLabel.setText(message);
            updateStatDisplay(healthLabel);

            if (controller.isGameOver()) showGameOverScreen();
            else if (controller.isVictory()) showVictoryScreen();
        });
    }

    /** Updates the Health/Strength/Shield display text */
    private void updateStatDisplay(Label healthLabel) {
        Player p = controller.getPlayer();

        healthLabel.setText("Health: " + p.getHealth());
        healthLabel.setStyle("-fx-text-fill: red; -fx-font-size: 32px; -fx-font-weight: bold;");

        statsLabel.setText(
                "Strength: " + p.getStrength() + "   Shield: " + p.getShield()
        );
        statsLabel.setStyle("-fx-text-fill: black; -fx-font-size: 26px; -fx-font-weight: bold;");
    }

    private void showOverlay(String text, String imagePath) {
        if (overlay != null) {
            ((StackPane) gridPane.getScene().getRoot()).getChildren().remove(overlay);
        }

        overlay = new VBox(40);
        overlay.setAlignment(Pos.CENTER);
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.8);");
        overlay.prefWidthProperty().bind(gridPane.getScene().widthProperty());
        overlay.prefHeightProperty().bind(gridPane.getScene().heightProperty());

        ImageView img = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        img.setFitWidth(300);
        img.setFitHeight(200);
        img.setPreserveRatio(true);

        Label label = new Label(text);
        label.setStyle("-fx-text-fill: red; -fx-font-size: 28px; -fx-font-weight: bold;");

        Button restartBtn = new Button("Restart");
        restartBtn.setOnAction(e -> restartGame());

        Button exitBtn = new Button("Exit");
        exitBtn.setOnAction(e -> System.exit(0));

        overlay.getChildren().addAll(img, label, restartBtn, exitBtn);
        ((StackPane) gridPane.getScene().getRoot()).getChildren().add(overlay);
    }

    private void showGameOverScreen() {
        showOverlay("You are dead!!!", "/images/game-over.png");
    }

    private void showVictoryScreen() {
        showOverlay("You are victorious!", "/images/Victory-royale.png");
    }

    private void restartGame() {
        controller.resetGame();
        infoLabel.setText("Welcome back to Treasure Island!");
        updateMap();
        updateInventory();
        updateStatDisplay(new Label()); // reset stat view

        if (overlay != null) {
            ((StackPane) gridPane.getScene().getRoot()).getChildren().remove(overlay);
            overlay = null;
        }
    }

    private void updateInventory() {
        inventoryBox.getChildren().clear();

        Label inventoryLabel = new Label("Inventory:");
        inventoryLabel.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: white;");
        inventoryBox.getChildren().add(inventoryLabel);

        for (Item item : controller.getPlayer().getInventory()) {
            Label itemLabel = new Label("• " + item.getName());
            itemLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: white;");
            inventoryBox.getChildren().add(itemLabel);
        }
    }

    private void updateMap() {
        mapRenderer.render(controller.getMap(), controller.getPlayer());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
