package org.example.psp.ui;

import org.example.psp.gameFiles.GameController;

public class UIUpdater {

    private final MapRenderer mapRenderer;
    private final InventoryPanel inventoryPanel;
    private final StatsPanel statsPanel;

    public UIUpdater(MapRenderer mapRenderer, InventoryPanel inventoryPanel, StatsPanel statsPanel) {
        this.mapRenderer = mapRenderer;
        this.inventoryPanel = inventoryPanel;
        this.statsPanel = statsPanel;
    }

    public void update(GameController controller) {
        mapRenderer.render(controller.getMap(), controller.getPlayer());
        inventoryPanel.update();
        statsPanel.update();
    }
}
