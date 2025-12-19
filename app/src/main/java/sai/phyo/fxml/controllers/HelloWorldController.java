package sai.phyo.fxml.controllers;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class HelloWorldController {
	@FXML
	private Label messageLabel;


	@FXML
	public void initialize() {
		messageLabel.setText("Hello, World from FXML!");
	}

	@FXML
	private void handleButtonClick() {
		messageLabel.setText("Button Clicked!");
	}

}