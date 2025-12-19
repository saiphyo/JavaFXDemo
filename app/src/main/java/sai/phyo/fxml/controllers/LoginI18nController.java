package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginI18nController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    @FXML
    private Label welcomeLabel;

    // ResourceBundle is injected automatically by FXMLLoader
    private ResourceBundle resources;

    /**
     * Initialize method receives ResourceBundle as parameter
     * This is called automatically after FXML loading
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.resources = resources;

        // You can access bundle values programmatically
        System.out.println("Current locale: " + resources.getLocale());
        System.out.println("App title: " + resources.getString("app.title"));
    }

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Validation with localized messages
        if (username.isEmpty() || password.isEmpty()) {
            // Get localized error message from bundle
            statusLabel.setText(resources.getString("message.empty"));
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
            return;
        }

        // Mock authentication
        if (username.equals("admin") && password.equals("admin")) {
            // Success message from bundle
            statusLabel.setText(resources.getString("message.success"));
            statusLabel.setStyle("-fx-text-fill: #27ae60;");
        } else {
            // Error message from bundle
            statusLabel.setText(resources.getString("message.error"));
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
    }

    @FXML
    public void handleClear() {
        usernameField.clear();
        passwordField.clear();
        statusLabel.setText("");

        // Reset welcome message from bundle
        welcomeLabel.setText(resources.getString("message.welcome"));
    }
}


