package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CardController {

    @FXML
    private Label titleLabel;

    @FXML
    private Label descriptionLabel;

    /**
     * Set card content programmatically
     */
    public void setCardContent(String title, String description) {
        titleLabel.setText(title);
        descriptionLabel.setText(description);
    }
}