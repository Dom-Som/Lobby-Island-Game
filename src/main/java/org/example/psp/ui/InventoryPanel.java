package org.example.psp.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.psp.gameFiles.Item;
import org.example.psp.gameFiles.Player;

public class InventoryPanel {

    private  Player player;
    private final VBox panel;



    public InventoryPanel(Player player) {
        this.player = player;
        this.panel = new VBox(10);
        this.panel.setAlignment(Pos.TOP_RIGHT);
        panel.setStyle("-fx-background-color: rgba(0,0,0,0.3); -fx-padding: 20px; -fx-border-radius: 10px;");

        update();
    }
    public void setPlayer(Player player) {
        this.player = player;
        update();
    }
    public VBox getPanel() {
        return panel;
    }

    public void update() {
        panel.getChildren().clear();

        Label inventoryLabel = new Label("Inventory:");
        inventoryLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        panel.getChildren().add(inventoryLabel);

        if (player.getInventory().isEmpty()) {
            Label emptyLabel = new Label("Empty");
            emptyLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: lightgray;");
            panel.getChildren().add(emptyLabel);
        } else {
            for (Item item : player.getInventory()) {
                Label itemLabel = new Label("• " + item.getName());
                itemLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");
                panel.getChildren().add(itemLabel);
            }
        }
    }
}
