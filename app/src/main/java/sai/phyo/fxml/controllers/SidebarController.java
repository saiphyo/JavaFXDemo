package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;

public class SidebarController {

    @FXML
    public void handleProfile() {
        System.out.println("Sidebar: Profile clicked");
    }

    @FXML
    public void handleDashboard() {
        System.out.println("Sidebar: Dashboard clicked");
    }

    @FXML
    public void handleReports() {
        System.out.println("Sidebar: Reports clicked");
    }

    @FXML
    public void handleLogout() {
        System.out.println("Sidebar: Logout clicked");
    }

    // Public methods to access from parent controller
    public void highlightMenu(String menuItem) {
        System.out.println("Sidebar: Highlighting " + menuItem);
    }
}