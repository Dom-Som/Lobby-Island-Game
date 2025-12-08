package org.example.psp.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.psp.gameFiles.GameController;

public class UIBuilder {

    private final GameController controller;
    private final int windowSize;

    private GridPane gridPane;
    private MapRenderer mapRenderer;
    private InventoryPanel inventoryPanel;
    private StatsPanel statsPanel;
    private OverlayManager overlayManager;
    private StackPane root;
    private Scene scene;

    public UIBuilder(GameController controller, int windowSize) {
        this.controller = controller;
        this.windowSize = windowSize;
    }

    public void build(Stage stage) {
        initPanels();
        initMap();
        buildLayout();
        setupScene(stage);
    }

    private void initPanels() {
        inventoryPanel = new InventoryPanel(controller.getPlayer());
        statsPanel = new StatsPanel(controller.getPlayer());
    }

    private void initMap() {
        gridPane = new GridPane();
        mapRenderer = new MapRenderer(gridPane, windowSize / controller.getMap().getWidth());
    }

    private void buildLayout() {
        BorderPane uiLayout = new BorderPane();
        uiLayout.setCenter(gridPane);
        uiLayout.setBottom(statsPanel.getPanel());

        root = new StackPane(uiLayout, inventoryPanel.getPanel());
        StackPane.setAlignment(inventoryPanel.getPanel(), Pos.TOP_RIGHT);

        overlayManager = new OverlayManager(root);
    }


    private void setupScene(Stage stage) {
        scene = new Scene(root, 1400, 900);
        stage.setScene(scene);
        stage.setTitle("Treasure Island");
        stage.show();
    }


    public MapRenderer getMapRenderer() { return mapRenderer; }
    public InventoryPanel getInventoryPanel() { return inventoryPanel; }
    public StatsPanel getStatsPanel() { return statsPanel; }
    public OverlayManager getOverlayManager() { return overlayManager; }
    public Scene getScene() { return scene; }
}
