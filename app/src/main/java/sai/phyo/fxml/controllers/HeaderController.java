package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.application.Platform;

public class HeaderController {

    @FXML
    public void handleHome() {
        System.out.println("Home clicked");
    }

    @FXML
    public void handleSettings() {
        System.out.println("Settings clicked");
    }

    @FXML
    public void handleExit() {
        System.out.println("Exit clicked");
        Platform.exit();
    }
}