package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginMain extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load FXML file
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("LoginView.fxml")
            );

            // Load the FXML and get root node
            VBox root = loader.load();

            // Create scene
            Scene scene = new Scene(root, 400, 450);

            // Configure stage
            primaryStage.setTitle("JavaFX FXML Demo");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();

            System.out.println("Application started successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error loading FXML: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

