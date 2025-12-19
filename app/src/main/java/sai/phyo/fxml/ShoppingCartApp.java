package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ShoppingCartApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Load FXML file
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/sai/phyo/fxml/views/ShoppingCart.fxml")
        );
        VBox root = loader.load();

        // Create scene
        Scene scene = new Scene(root, 550, 600);

        stage.setTitle("Shopping Cart - FXML Advanced Features");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}