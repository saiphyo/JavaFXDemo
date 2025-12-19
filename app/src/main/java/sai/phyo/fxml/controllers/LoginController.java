package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    /**
     * Initializes the controller after FXML is loaded
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("LoginController initialized!");
        statusLabel.setText("Ready to login...");
        statusLabel.setStyle("-fx-text-fill: #7f8c8d;");
    }

    /**
     * Handles login button click
     */
    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password!");
            return;
        }

        // Simple authentication (demo purposes)
        if (username.equals("admin") && password.equals("admin123")) {
            showSuccess("✓ Login successful! Welcome, " + username + "!");
        } else {
            showError("✗ Invalid credentials! Try again.");
        }
    }

    /**
     * Handles clear button click
     */
    @FXML
    public void handleClear() {
        usernameField.clear();
        passwordField.clear();
        statusLabel.setText("Fields cleared.");
        statusLabel.setStyle("-fx-text-fill: #7f8c8d;");
    }

    /**
     * Display success message
     */
    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
    }

    /**
     * Display error message
     */
    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
    }
}
