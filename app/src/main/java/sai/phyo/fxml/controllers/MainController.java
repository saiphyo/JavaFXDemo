package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private Label resultLabel;

    @FXML
    public void handleSubmit() {
        String name = nameField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || email.isEmpty()) {
            resultLabel.setText("❌ Please fill in all fields");
            resultLabel.setStyle("-fx-text-fill: #e74c3c;");
        } else {
            resultLabel.setText("✓ Data saved: " + name + " (" + email + ")");
            resultLabel.setStyle("-fx-text-fill: #27ae60;");
        }
    }
}