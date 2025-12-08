package org.example.psp.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.psp.gameFiles.Player;

public class StatsPanel {

    private Player player;
    private final VBox panel;

    private final Label healthLabel;
    private final Label strengthLabel;
    private final Label shieldLabel;

    public StatsPanel(Player player) {
        this.player = player;
        this.panel = new VBox(10);
        this.panel.setAlignment(Pos.TOP_LEFT);
        panel.setStyle("-fx-background-color: rgba(0,0,0,0.3); -fx-padding: 20px; -fx-border-radius: 10px;");


        healthLabel = new Label();
        strengthLabel = new Label();
        shieldLabel = new Label();

        panel.getChildren().addAll(healthLabel, strengthLabel, shieldLabel);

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
        healthLabel.setText("Health: " + player.getHealth());
        healthLabel.setStyle("-fx-text-fill: red; -fx-font-size: 20px; -fx-font-weight: bold;");

        strengthLabel.setText("Strength: " + player.getStrength());
        strengthLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        shieldLabel.setText("Shield: " + player.getShield());
        shieldLabel.setStyle("-fx-text-fill: cyan; -fx-font-size: 18px; -fx-font-weight: bold;");
    }
}
