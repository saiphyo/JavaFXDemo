package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import sai.phyo.fxml.controllers.PropertyExampleController;

/**
 * Main launcher for FXML Property Examples
 * Tests both attribute-based and property-element-based property setting
 */
public class PropertyExampleMain extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the FXML file
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("PropertyExample.fxml")
        );
        Parent root = loader.load();

        // Get the controller
        PropertyExampleController controller = loader.getController();
        System.out.println("Controller loaded: " + controller.getClass().getName());

        // Create and show scene
        Scene scene = new Scene(root);
        primaryStage.setTitle("FXML Property Setting Examples");
        primaryStage.setScene(scene);
        primaryStage.show();

        System.out.println("Application started successfully!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
