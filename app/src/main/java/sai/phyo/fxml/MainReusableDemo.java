package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainReusableDemo extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load main.fxml (which includes header.fxml)
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/sai/phyo/fxml/views/cards-layout.fxml")
        );
        VBox root = loader.load();

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("FXML Include Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}