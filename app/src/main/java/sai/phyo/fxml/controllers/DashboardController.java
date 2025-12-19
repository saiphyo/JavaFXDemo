package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML
    private Label contentLabel;

    // ========== NESTED CONTROLLER INJECTION ==========
    // Naming pattern: {fx:id}Controller
    // fx:id="sidebar" → sidebarController field
    @FXML
    private SidebarController sidebarController;

    /**
     * Access nested controller from parent
     */
    @FXML
    public void showSidebarStatus() {
        System.out.println("Dashboard: Accessing sidebar controller");

        // Call public method on sidebar controller
        sidebarController.highlightMenu("Profile");

        contentLabel.setText("✓ Sidebar controller accessed successfully!");
        contentLabel.setStyle("-fx-text-fill: #27ae60;");
    }

    /**
     * Initialize method for setup
     */
    @FXML
    public void initialize() {
        System.out.println("Dashboard initialized");
        System.out.println("Sidebar controller available: " + (sidebarController != null));
    }
}