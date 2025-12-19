package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginControllerConstant implements Initializable {

    @FXML private VBox rootPane;
    @FXML private Label titleLabel;
    @FXML private TextField usernameField;
    @FXML private Button loginButton;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Apply constants to UI components
        rootPane.setPrefWidth(Constants.WINDOW_WIDTH);
        rootPane.setPrefHeight(Constants.WINDOW_HEIGHT);
        rootPane.setSpacing(Constants.DEFAULT_SPACING);
        rootPane.setStyle("-fx-padding: " + Constants.DEFAULT_PADDING + ";");

        // Apply color constants
        titleLabel.setStyle("-fx-font-size: 24; -fx-text-fill: " + Constants.PRIMARY_COLOR + ";");
        loginButton.setStyle("-fx-background-color: " + Constants.PRIMARY_COLOR + "; -fx-text-fill: white;");
    }

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        if (username.isEmpty()) {
            titleLabel.setStyle("-fx-text-fill: " + Constants.ERROR_COLOR + ";");
        } else {
            titleLabel.setStyle("-fx-text-fill: " + Constants.SUCCESS_COLOR + ";");
        }
    }
}